package p114io.reactivex.observers;

/* renamed from: io.reactivex.observers.BaseTestConsumer$TestWaitStrategy */
public enum BaseTestConsumer$TestWaitStrategy implements Runnable {
    SPIN {
        @Override // p114io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
        public void run() {
        }
    },
    YIELD {
        @Override // p114io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
        public void run() {
            Thread.yield();
        }
    },
    SLEEP_1MS {
        @Override // p114io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(1);
        }
    },
    SLEEP_10MS {
        @Override // p114io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(10);
        }
    },
    SLEEP_100MS {
        @Override // p114io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(100);
        }
    },
    SLEEP_1000MS {
        @Override // p114io.reactivex.observers.BaseTestConsumer$TestWaitStrategy
        public void run() {
            BaseTestConsumer$TestWaitStrategy.sleep(1000);
        }
    };

    public abstract void run();

    static void sleep(int i) {
        try {
            Thread.sleep((long) i);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
