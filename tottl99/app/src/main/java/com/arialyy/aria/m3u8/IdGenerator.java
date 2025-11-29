package com.arialyy.aria.m3u8;

/* loaded from: classes.dex */
public final class IdGenerator {
    private static volatile IdGenerator INSTANCE = null;
    private static final long beginTs = 1483200000000L;
    private long processId;
    private long lastTs = 0;
    private int processIdBits = 10;
    private long sequence = 0;
    private int sequenceBits = 12;

    private IdGenerator() {
    }

    public IdGenerator(long j) {
        if (j <= (1 << 10) - 1) {
            this.processId = j;
            return;
        }
        throw new RuntimeException("进程ID超出范围，设置位数" + this.processIdBits + "，最大" + ((1 << this.processIdBits) - 1));
    }

    public static synchronized IdGenerator getInstance() {
        IdGenerator idGenerator;
        synchronized (IdGenerator.class) {
            if (INSTANCE == null) {
                INSTANCE = new IdGenerator();
            }
            idGenerator = INSTANCE;
        }
        return idGenerator;
    }

    private long nextTs(long j) {
        long timeGen;
        do {
            timeGen = timeGen();
        } while (timeGen <= j);
        return timeGen;
    }

    private long timeGen() {
        return System.currentTimeMillis();
    }

    public synchronized long nextId() {
        long j;
        int i;
        int i2;
        long timeGen = timeGen();
        long j2 = this.lastTs;
        if (timeGen < j2) {
            timeGen = nextTs(j2);
        }
        long j3 = this.lastTs;
        if (timeGen == j3) {
            long j4 = (this.sequence + 1) & ((1 << this.sequenceBits) - 1);
            this.sequence = j4;
            if (j4 == 0) {
                timeGen = nextTs(j3);
            }
        } else {
            this.sequence = 0L;
        }
        this.lastTs = timeGen;
        j = timeGen - beginTs;
        i = this.processIdBits;
        i2 = this.sequenceBits;
        return (j << (i + i2)) | (this.processId << i2) | this.sequence;
    }
}
