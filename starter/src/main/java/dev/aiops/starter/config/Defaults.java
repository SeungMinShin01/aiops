package dev.aiops.starter.config;

import java.time.Duration;

/** Starter 기본값. 팀이 설정하지 않으면 이 값을 쓴다 */
public final class Defaults {

    /**
     * 수집 서버 주소 (운영, D-112). 팀은 키만 넣으면 여기로 보낸다.
     * 키를 실어 보내므로 반드시 https다.
     * 로컬 개발에서는 aiops.endpoint=http://localhost:8080 으로 덮어쓴다.
     * 이 값을 바꾸면 Starter를 새 태그로 다시 내야 한다 (이미 받은 팀은 옛 주소로 보낸다).
     */
    public static final String ENDPOINT = "https://ingest.ai-ops.site";

    public static final int BUFFER_CAPACITY = 1_000;
    public static final int BUFFER_CAPACITY_MIN = 100;
    public static final int BUFFER_CAPACITY_MAX = 10_000;

    public static final Duration FLUSH_INTERVAL = Duration.ofSeconds(5);
    public static final Duration FLUSH_INTERVAL_MIN = Duration.ofSeconds(1);
    public static final Duration FLUSH_INTERVAL_MAX = Duration.ofSeconds(60);

    public static final String UNKNOWN_APP = "unknown";

    private Defaults() {
    }
}