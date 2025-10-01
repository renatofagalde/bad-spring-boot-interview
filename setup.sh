#!/bin/bash

START_DATE="2025-10-01"
END_DATE="2026-01-31"

current_date="$START_DATE"

while [[ "$current_date" < "$END_DATE" ]] || [[ "$current_date" == "$END_DATE" ]]; do

  # gera quantidade aleatória de commits no dia (30 a 60)
  commits=$((RANDOM % 31 + 30))

  echo "📅 $current_date -> $commits commits"

  for ((i=1; i<=commits; i++)); do
    hour=$((RANDOM % 24))
    min=$((RANDOM % 60))
    sec=$((RANDOM % 60))

    commit_date="$current_date $hour:$min:$sec"

    echo "commit $current_date $i" >> fake.txt

    GIT_AUTHOR_DATE="$commit_date" \
    GIT_COMMITTER_DATE="$commit_date" \
    git add .

    git commit -m "commit retroativo $current_date $i" --date="$commit_date" > /dev/null
  done

  current_date=$(date -I -d "$current_date + 1 day")
done

echo "🚀 commits gerados! agora dá um git push"