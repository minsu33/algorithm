"""백준/ 폴더를 읽어 README.md의 문제 목록을 다시 쓴다."""
import re
from collections import Counter
from pathlib import Path
from urllib.parse import quote

ROOT = Path(__file__).resolve().parents[2]
SOLVED = ROOT / "백준"
README = ROOT / "README.md"
START, END = "<!-- problems:start -->", "<!-- problems:end -->"
TIERS = ["Ruby", "Diamond", "Platinum", "Gold", "Silver", "Bronze", "Unrated"]
HEADER = re.compile(r"^# \[(.+?)\] (.+) - (\d+)")


def problems():
    for doc in SOLVED.glob("*/*/README.md"):
        m = HEADER.match(doc.read_text(encoding="utf-8").splitlines()[0])
        if m:
            level, title, number = m.groups()
            yield int(number), title.strip(), level, doc.parent.relative_to(ROOT)


def render():
    rows = sorted(problems())
    count = Counter(level.split()[0] for _, _, level, _ in rows)
    summary = ", ".join(f"{t} {count[t]}" for t in TIERS if count[t])
    lines = [
        f"{len(rows)}문제 ({summary})" if rows else "아직 푼 문제가 없습니다.",
        "",
        "| 번호 | 제목 | 난이도 | 코드 |",
        "| --- | --- | --- | --- |",
    ]
    for number, title, level, folder in rows:
        link = quote(folder.as_posix())
        lines.append(
            f"| [{number}](https://www.acmicpc.net/problem/{number}) "
            f"| {title} | {level} | [보기]({link}) |"
        )
    return "\n".join(lines)


text = README.read_text(encoding="utf-8")
head, rest = text.split(START, 1)
_, tail = rest.split(END, 1)
README.write_text(f"{head}{START}\n{render()}\n{END}{tail}", encoding="utf-8")
