```
btmp는 리눅스·유닉스 시스템에서 로그인 실패 시도를 기록하는 바이너리 로그 파일(보통 /var/log/btmp)이에요. 
[1] (https://rainbound.tistory.com/1118), [2] (https://pikabu.tistory.com/94)
```
# 핵심 정리
```
• 기록 내용: 잘못된 비밀번호 입력, 존재하지 않는 계정 시도, 인증 실패 등 로그인 실패 이력(사용자명, IP/호스트, 터미널, 시각 등)
• 파일 형식: 바이너리 파일이라 cat이나 vi로 바로 읽으면 깨져 보임
• 조회 명령어: sudo lastb (또는 last -f /var/log/btmp)
• 활용 목적: 브루트포스(무차별 대입) 공격이나 무단 접근 시도 모니터링 
[1] (https://m.blog.naver.com/renucs/221115878603), [2] (https://m.blog.naver.com/gogojinny80/110050283645), [3] (https://hippogrammer.tistory.com/288), [4] (https://rainbound.tistory.com/1118), [5] (https://pikabu.tistory.com/94)
```

# 자주 같이 보는 로그와 비교

```
로그 파일	기록 대상	대표 조회 명령어
btmp (/var/log/btmp)	로그인 실패 기록	lastb
wtmp (/var/log/wtmp)	로그인/로그아웃, 부팅·종료 이력	last
utmp (/var/run/utmp 등)	현재 접속 중인 사용자	w, who
lastlog (/var/log/lastlog)	계정별 마지막 로그인 기록	lastlog

자세한 비교나 로그 해석 예시는 btmp, wtmp 설명 글이나 리눅스 로그 정리 글에서도 확인할 수 있어요.
[1] (https://rainbound.tistory.com/1118), [2] (https://securityspecialist.tistory.com/203)
```
# 용량이 커졌을 때 참고
```
외부 SSH 접속 시도가 많으면 /var/log/btmp가 금방 커질 수 있어요. 
무작정 지우기 전에 lastb로 공격 IP를 먼저 확인하고, 비우려면 보통 
logrotate를 쓰거나 빈 파일로 초기화(truncate / touch + 권한 유지)하는 방식을 씁니다.
[1] (https://m.blog.naver.com/stereok2/221766020941), [2] (https://pikabu.tistory.com/94)
지금 btmp를 확인하려는 목적이나 환경(로컬 VM, 외부 SSH 서버, 로그 용량 정리 등)을 
알려주시면 필요한 명령어 옵션이나 보안 조치를 더 딱 맞게 정리해 드릴게요.
```
