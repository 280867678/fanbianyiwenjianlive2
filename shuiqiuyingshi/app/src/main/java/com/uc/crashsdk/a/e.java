package com.uc.crashsdk.a;

/* compiled from: ProGuard */
/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: a */
    static final /* synthetic */ boolean f4894a = true;

    /* renamed from: b */
    private final int f4895b;
    private final Object[] c;

    public e(int i) {
        this.f4895b = i;
        this.c = null;
    }

    public e(int i, Object[] objArr) {
        this.f4895b = i;
        this.c = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.f4895b;
        if (i == 10) {
            f.a(i, this.c);
        } else if (i == 500) {
            d.a(i);
        } else if (i == 700) {
            com.uc.crashsdk.f.b(i);
        } else if (i == 800) {
            g.a(i);
        } else if (i != 201 && i != 202) {
            switch (i) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                    com.uc.crashsdk.b.a(i);
                    return;
                default:
                    switch (i) {
                        case 301:
                        case 302:
                        case 303:
                            h.a(i, this.c);
                            return;
                        default:
                            switch (i) {
                                case 401:
                                case 402:
                                case 403:
                                    break;
                                default:
                                    switch (i) {
                                        case 405:
                                        case 406:
                                        case 407:
                                        case 408:
                                        case 409:
                                        case 410:
                                        case 411:
                                        case 412:
                                        case 413:
                                        case 414:
                                        case 415:
                                        case 416:
                                            break;
                                        default:
                                            a.d("crashsdk", "Unknown async runnable: " + toString());
                                            if (!f4894a) {
                                                throw new AssertionError();
                                            }
                                            return;
                                    }
                            }
                            com.uc.crashsdk.e.a(i, this.c);
                            return;
                    }
            }
        } else {
            com.uc.crashsdk.a.a(i);
        }
    }

    public final boolean a() {
        int i = this.f4895b;
        if (i != 451 && i != 452) {
            switch (i) {
                case 351:
                case 352:
                case 353:
                case 354:
                    return h.b(i, this.c);
                default:
                    switch (i) {
                        case 751:
                        case 752:
                        case 753:
                        case 754:
                        case 755:
                        case 756:
                            return com.uc.crashsdk.f.a(i, this.c);
                        default:
                            a.d("crashsdk", "Unknown sync runnable: " + toString());
                            if (!f4894a) {
                                throw new AssertionError();
                            }
                            return false;
                    }
            }
        }
        return com.uc.crashsdk.e.b(i, this.c);
    }

    public String toString() {
        return super.toString() + "@action_" + this.f4895b;
    }
}
