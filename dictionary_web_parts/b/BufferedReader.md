```
import java.io.BufferedReader;는
자바 표준 라이브러리(java.io 패키지)에 있는 BufferedReader 클래스를 현재
소스 파일에서 짧은 이름으로 쓸 수 있게 불러오는 선언입니다. 
[1] (https://komas.tistory.com/41), [2] (https://labex.io/ko/tutorials/java-efficient-text-processing-with-java-bufferedreader-117473)
이 구문이 없으면 코드에서 BufferedReader를 쓸 때마다 java.io.BufferedReader처럼 패키지 경로를 풀네임으로 적어야 합니다.
```

# 왜 BufferedReader를 쓰나요?
```
• 버퍼링으로 성능 개선: 입력을 한 글자씩 바로 처리하지 않고 메모리 버퍼에 모았다가 한 번에 읽어 와서 입출력 효율이 좋아집니다.
• 줄 단위 읽기 편리: readLine()으로 한 줄(String)을 통째로 읽기 쉽습니다.
• 코딩테스트·대량 입력에 유리: Scanner보다 입력이 많을 때 속도 면에서 유리한 편입니다. 
[1] (https://www.youtube.com/watch?v=o0bM23DTXBw&t=29), [2] (https://lee-dev-log.tistory.com/97), 
[3] (https://chloe-ki.tistory.com/entry/java-bufferedreader-and-bufferedwriter-methods-and-exception-handling), 
[4] (https://labex.io/ko/tutorials/java-efficient-text-processing-with-java-bufferedreader-117473), [5] (https://komas.tistory.com/41)
```

# 자주 같이 쓰는 조합
```
보통 표준 입력(System.in)을 문자로 바꾸는 InputStreamReader와 예외 처리를 위한 IOException을 함께 불러옵니다. 
[1] (https://komas.tistory.com/41), [2] (https://danyoujeong.tistory.com/215), 
[3] (https://velog.io/@focusonmx/Java-%EB%B9%A0%EB%A5%B8-%EC%9E%85%EC%B6%9C%EB%A0%A5)
```
```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
    }
}
```
```
참고로 readLine()은 String을 돌려주므로 숫자가 필요하면 Integer.parseInt() 등으로 변환해야 하고, 
IOException 처리가 필요합니다. 자세한 사용 예시는 Java BufferedReader와 BufferedWriter 사용법과
기본원리나 Java 빠른 입출력 정리에서도 확인할 수 있습니다.
[1] (https://www.youtube.com/watch?v=o0bM23DTXBw&t=29), [2] (https://komas.tistory.com/41),
[3] (https://danyoujeong.tistory.com/215), [4] (https://velog.io/@focusonmx/Java-%EB%B9%A0%EB%A5%B8-%EC%9E%85%EC%B6%9C%EB%A0%A5)
지금 콘솔 입력과 파일 읽기 중 어디에 쓰려는 건지 알려주시면, 공백 구분 파싱이나 예외 처리까지 포함한 맞춤형 예제를 드릴게요.
```
