package com.shiro.droid;

final class RetryPolicy {
    private static final int MAX_ATTEMPTS = 8;
    private RetryPolicy() {}
    static int next(int attempt, boolean wasUp, boolean reconnect, boolean failover) {
        if (wasUp) return reconnect ? 0 : -1;
        int next = attempt + 1;
        return next < (failover ? MAX_ATTEMPTS : 1) ? next : -1;
    }
}
