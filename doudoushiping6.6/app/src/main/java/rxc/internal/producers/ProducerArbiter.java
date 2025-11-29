package rxc.internal.producers;

import rxc.Producer;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public final class ProducerArbiter implements Producer {
    static final Producer NULL_PRODUCER = new Producer() { // from class: rxc.internal.producers.ProducerArbiter.1
        @Override // rxc.Producer
        public void request(long j) {
        }
    };
    Producer currentProducer;
    boolean emitting;
    long missedProduced;
    Producer missedProducer;
    long missedRequested;
    long requested;

    @Override // rxc.Producer
    public void request(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(CryptoBox.decrypt("0F90828E79B2E8B08A89D6C8FC57E49F"));
        } else if (j != 0) {
            synchronized (this) {
                if (this.emitting) {
                    this.missedRequested += j;
                    return;
                }
                this.emitting = true;
                try {
                    long j2 = this.requested + j;
                    if (j2 < 0) {
                        j2 = Long.MAX_VALUE;
                    }
                    this.requested = j2;
                    Producer producer = this.currentProducer;
                    if (producer != null) {
                        producer.request(j);
                    }
                    emitLoop();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            }
        }
    }

    public void produced(long j) {
        if (j > 0) {
            synchronized (this) {
                if (this.emitting) {
                    this.missedProduced += j;
                    return;
                }
                this.emitting = true;
                try {
                    long j2 = this.requested;
                    if (j2 != Long.MAX_VALUE) {
                        long j3 = j2 - j;
                        if (j3 >= 0) {
                            this.requested = j3;
                        } else {
                            throw new IllegalStateException(CryptoBox.decrypt("818CF968B3A8E543282272987659DB87A5BBA61DEC1A6373D54572940A72954347D7A558EE08291C"));
                        }
                    }
                    emitLoop();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException(CryptoBox.decrypt("A683BF4F775327FAC9B5CB80A0B2452F"));
        }
    }

    public void setProducer(Producer producer) {
        synchronized (this) {
            if (this.emitting) {
                if (producer == null) {
                    producer = NULL_PRODUCER;
                }
                this.missedProducer = producer;
                return;
            }
            this.emitting = true;
            try {
                this.currentProducer = producer;
                if (producer != null) {
                    producer.request(this.requested);
                }
                emitLoop();
            } catch (Throwable th) {
                synchronized (this) {
                    this.emitting = false;
                    throw th;
                }
            }
        }
    }

    public void emitLoop() {
        while (true) {
            synchronized (this) {
                long j = this.missedRequested;
                long j2 = this.missedProduced;
                Producer producer = this.missedProducer;
                if (j == 0 && j2 == 0 && producer == null) {
                    this.emitting = false;
                    return;
                }
                this.missedRequested = 0L;
                this.missedProduced = 0L;
                this.missedProducer = null;
                long j3 = this.requested;
                if (j3 != Long.MAX_VALUE) {
                    long j4 = j3 + j;
                    if (j4 < 0 || j4 == Long.MAX_VALUE) {
                        this.requested = Long.MAX_VALUE;
                        j3 = Long.MAX_VALUE;
                    } else {
                        j3 = j4 - j2;
                        if (j3 >= 0) {
                            this.requested = j3;
                        } else {
                            throw new IllegalStateException(CryptoBox.decrypt("524CE6E59B1F0388CAE1CBCCFAA1D2D6C9CD9BEACC1B0B8D0CD5301871B0B96B"));
                        }
                    }
                }
                if (producer == null) {
                    Producer producer2 = this.currentProducer;
                    if (!(producer2 == null || j == 0)) {
                        producer2.request(j);
                    }
                } else if (producer == NULL_PRODUCER) {
                    this.currentProducer = null;
                } else {
                    this.currentProducer = producer;
                    producer.request(j3);
                }
            }
        }
    }
}
