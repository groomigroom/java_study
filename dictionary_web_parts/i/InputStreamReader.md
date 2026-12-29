```
java.io.InputStreamReader는 바이트 스트림(InputStream)을 문자 스트림(Reader)으로 바꿔 주는 다리(어댑터) 역할을 해요. 
[1] (https://wikidocs.net/288652), [2] (https://www.youtube.com/watch?v=XyTqtP2UOec&t=1), 
[3] (https://m.blog.naver.com/minhyupp/189287107)
예를 들어 System.in이나 네트워크 소켓, 파일 스트림처럼 바이트 단위로 들어오는 입력을 지정된 문자 집합(UTF-8 등)으로 
디코딩해서 char 단위로 읽을 수 있게 해 줍니다. 
[1] (https://learn.microsoft.com/ko-kr/dotnet/api/java.io.inputstreamreader?view=net-android-34.0), 
[2] (https://hyeonjeong-jang-0302.inblog.io/inputstream%EA%B3%BC-inputstreamreader-13994), [3] (https://wikidocs.net/288652), [4] (https://m.blog.naver.com/minhyupp/189287107)
```

# 왜 필요할까?
```
• InputStream의 한계 보완: 바이트 단위로만 읽으면 한글처럼 여러 바이트가 합쳐져야 하는 문자를 다루기 번거롭거나 깨지기 쉬워요.
• 인코딩 지정 가능: 기본 문자 집합을 쓰거나, 생성자에 Charset / 인코딩 이름을 넘겨서 바이트를 문자로 해석하는 기준을 맞출 수 있어요.
• BufferedReader와 조합: 보통 단독으로 쓰기보다 BufferedReader 사용법 정리처럼 BufferedReader로 감싸서 한 줄씩(readLine())
효율적으로 읽는 패턴으로 많이 써요. 
[1] (https://blog.naver.com/pisibook/221581137044?viewType=pc), 
[2] (https://learn.microsoft.com/ko-kr/dotnet/api/java.io.inputstreamreader?view=net-android-34.0), 
[3] (https://wikidocs.net/288652), [4] (https://silverji.tistory.com/36), 
[5] (https://wecanit.tistory.com/22), [6] (https://sy99.tistory.com/20), [7] (http://bbs.nicklib.com/library/javaapi/java/io/InputStreamReader.html)
```
```java
BufferedReader br = new BufferedReader(
    new InputStreamReader(System.in, StandardCharsets.UTF_8)
);
String line = br.readLine();
```

# 한 줄 요약
```
InputStream(바이트) → InputStreamReader(디코딩·문자 변환) → BufferedReader(버퍼링·줄 단위 읽기) 순서로 이어 붙이는 중간 연결고리예요.
더 자세한 개념 정리는 Java IO 클래스 정리나 InputStreamReader 설명 글에서도 볼 수 있어요.
[1] (https://learn.microsoft.com/ko-kr/dotnet/api/java.io.inputstreamreader?view=net-android-34.0), [2] (https://silverji.tistory.com/36), [3] (https://m.blog.naver.com/minhyupp/189287107)
원하시는 방향에 맞춰 더 깊게 정리해 드릴 수 있어요:
UTF-8 인코딩 지정과 파일/소켓 입력 예제Scanner vs BufferedReader 성능·입력 처리 차이출력 쪽 대응 클래스인 OutputStreamWriter와의 비교
```
