```
su 로그(sulog)는 유닉스·리눅스 시스템에서 su(Substitute/Switch User)
명령어로 계정을 전환하려 한 기록을 남기는 로그입니다.
누가, 언제, 어떤 계정에서 어떤 계정으로 전환을 시도했고 성공·실패했는지를 추적할 때 씁니다.
[1] (https://blog.naver.com/paradox1573/40122119299), [2] (https://byounghee.tistory.com/48), [3] (https://itwiki.kr/w/%EB%A6%AC%EB%88%85%EC%8A%A4_sulog)
```

# 어디에 저장되나?
```
OS나 배포판에 따라 위치가 다릅니다.
[1] (https://itwiki.kr/w/%EB%A6%AC%EB%88%85%EC%8A%A4_sulog)
• 솔라리스(Solaris) 등 일부 유닉스: /var/adm/sulog
• 리눅스(RHEL·Rocky·CentOS 계열): 보통 /var/log/secure (또는 journald 구성이면 journalctl)
• 리눅스(Debian·Ubuntu 계열): 보통 /var/log/auth.log
• 별도 지정 시: 환경이나 syslog/rsyslog 설정에 따라 /var/log/sulog 등으로 분리해 남길 수도 있습니다. 
[1] (https://wikidocs.net/356385), [2] (https://whitestudy.tistory.com/50), [3] (https://blog.naver.com/webpioneer/60161119127?viewType=pc), [4] (https://soyali.tistory.com/24), [5] (https://blog.naver.com/kaiser_80/80121779304?viewType=pc), [6] (https://itwiki.kr/w/%EB%A6%AC%EB%88%85%EC%8A%A4_sulog)
```
# 주로 기록되는 내용
```
• 날짜와 시각
• 성공/실패 여부 (+ 성공, - 실패 등)
• 사용한 터미널(TTY)
• 전환 시도 계정 → 대상 계정(예: 일반 사용자 → root) 
[1] (https://blog.naver.com/paradox1573/40122119299), [2] (https://itwiki.kr/w/%EB%A6%AC%EB%88%85%EC%8A%A4_sulog)
```
# 확인 방법과 보안상 의미
```
• 확인 예시: RHEL/Rocky 계열은 sudo grep "su" /var/log/secure, Debian/Ubuntu 계열은 sudo grep 
"su" /var/log/auth.log로 훑어볼 수 있습니다. 자세한 구조와 분석 맥락은 리눅스 sulog 문서나 
리눅스 su/su - 로그 확인 정리에서 참고할 수 있습니다.
• 보안 점검: su 전환은 utmp/wtmp에 그대로 반영되지 않는 경우가 있어, 
권한 상승(특히 root 전환)이나 반복된 실패 기록을 볼 때 중요한 단서가 됩니다. 
[1] (https://blog.naver.com/paradox1573/40122119299), [2] (https://soyali.tistory.com/24), [3] (https://itwiki.kr/w/%EB%A6%AC%EB%88%85%EC%8A%A4_sulog)
원하시는 방향에 맞춰 더 자세히 정리해 드릴 수 있어요.
• 사용 중인 배포판 및 버전 (예: Rocky Linux, Ubuntu)
• 확인하려는 목적 (인증 실패 원인 파악, 보안 점검, 별도 로그 파일 분리)
```
