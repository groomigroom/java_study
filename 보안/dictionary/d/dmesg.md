```
dmesg(diagnostic message)는 리눅스·BSD 등 유닉스 계열 운영체제에서 커널 메시지 버퍼(링 버퍼)에 
쌓인 로그를 출력하는 명령어예요. 부팅 과정의 기록은 물론, 실행 중에 발생한 하드웨어 인식·드라이버 
오류·메모리 부족(OOM) 같은 진단 메시지를 확인할 때 씁니다. 
[1] (https://wikidocs.net/266815), [2] (https://eehoeskrap.tistory.com/259), [3] (https://myit.tistory.com/35), [4] (https://monkeybusiness.tistory.com/651), [5] (https://thalals.tistory.com/457)
```
# 주요 용도
```
• 부팅·초기화 점검: 커널이 올라오면서 어디서 멈추거나 실패했는지 추적
• 하드웨어/드라이버 문제 확인: USB 탈부착, 디스크 타임아웃, 네트워크 인터페이스 상태 변화 확인
• 장애 분석: I/O 에러, 커널 패닉, OOM Killer 작동 기록 파악 
[1] (https://ko.wikipedia.org/wiki/Dmesg), [2] (https://bookfriend.tistory.com/entry/%EC%B4%88%EB%B3%B4%EB%8F%84-%EC%89%BD%EA%B2%8C-%EC%9D%B4%ED%95%B4%ED%95%98%EB%8A%94-dmesg-%EC%82%AC%EC%9A%A9%EB%B2%95%EA%B3%BC-%EC%8B%A4%EC%A0%84-%ED%8C%81), [3] (https://jjeongil.tistory.com/1786), [4] (https://wikidocs.net/266815), [5] (https://eehoeskrap.tistory.com/259), [6] (https://monkeybusiness.tistory.com/651), [7] (https://thalals.tistory.com/457)
```
# 자주 쓰는 예시
```
• dmesg -T : 타임스탬프를 사람이 읽을 수 있는 날짜·시간으로 표시
• dmesg -H : 페이지 단위로 보기 쉽게 출력
• dmesg -w (또는 --follow) : 새 커널 로그를 실시간으로 추적
• dmesg -l err,warn : 에러·경고 수준 메시지만 필터링
• dmesg | grep -i usb : 특정 장치나 키워드만 검색 
[1] (https://wikidocs.net/266815), [2] (https://bookfriend.tistory.com/entry/%EC%B4%88%EB%B3%B4%EB%8F%84-%EC%89%BD%EA%B2%8C-%EC%9D%B4%ED%95%B4%ED%95%98%EB%8A%94-dmesg-%EC%82%AC%EC%9A%A9%EB%B2%95%EA%B3%BC-%EC%8B%A4%EC%A0%84-%ED%8C%81), [3] (https://myit.tistory.com/35), [4] (https://monkeybusiness.tistory.com/651), [5] (https://jjeongil.tistory.com/1786)
출력이 길어 less와 함께 쓰는 경우가 많고, 배포판이나 보안 설정에 따라 일반 사용자 
조회가 막혀 있으면 sudo나 kernel.dmesg_restrict 설정이 필요할 수 있어요. 
부팅 직후 로그 파일은 /var/log/dmesg 경로에 남기도 합니다. 더 자세한 옵션이나 
사례는 dmesg - 위키백과나 우분투와 WSL dmesg 가이드에서 확인할 수 있어요.
[1] (https://ko.wikipedia.org/wiki/Dmesg), [2] (https://wikidocs.net/266815), [3] (https://eehoeskrap.tistory.com/259), [4] (https://jjeongil.tistory.com/1786)
지금 겪고 있는 증상이나 확인하려는 장치 (예: USB 인식 실패, 디스크 오류, OOM)를 알려주시면 원인 파악에 볼 만한 키워드와 명령어를 좁혀드릴게요.
```
