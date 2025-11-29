package com.p380uc.crashsdk.p381a;

import com.p380uc.crashsdk.C6419a;
import com.p380uc.crashsdk.C6429b;
import com.p380uc.crashsdk.C6432e;
import com.p380uc.crashsdk.C6437f;

/* renamed from: com.uc.crashsdk.a.e */
/* loaded from: classes.dex */
public class RunnableC6424e implements Runnable {

    /* renamed from: a */
    static final /* synthetic */ boolean f25797a = true;

    /* renamed from: b */
    private final int f25798b;

    /* renamed from: c */
    private final Object[] f25799c;

    public RunnableC6424e(int i) {
        this.f25798b = i;
        this.f25799c = null;
    }

    public RunnableC6424e(int i, Object[] objArr) {
        this.f25798b = i;
        this.f25799c = objArr;
    }

    /* renamed from: a */
    public final boolean m4508a() {
        int i = this.f25798b;
        if (i == 451 || i == 452) {
            return C6432e.m4265b(i, this.f25799c);
        }
        switch (i) {
            case 351:
            case 352:
            case 353:
            case 354:
                return C6427h.m4443b(i, this.f25799c);
            default:
                switch (i) {
                    case 751:
                    case 752:
                    case 753:
                    case 754:
                    case 755:
                    case 756:
                        return C6437f.m4178a(i, this.f25799c);
                    default:
                        C6420a.m4536d("crashsdk", "Unknown sync runnable: " + toString());
                        if (!f25797a) {
                            throw new AssertionError();
                        }
                        return false;
                }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.f25798b;
        if (i == 10) {
            C6425f.m4503a(i, this.f25799c);
        } else if (i == 500) {
            C6423d.m4517a(i);
        } else if (i == 700) {
            C6437f.m4166b(i);
        } else if (i == 800) {
            C6426g.m4497a(i);
        } else if (i == 201 || i == 202) {
            C6419a.m4577a(i);
        } else {
            switch (i) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                    C6429b.m4385a(i);
                    return;
                default:
                    switch (i) {
                        case 301:
                        case 302:
                        case 303:
                            C6427h.m4459a(i, this.f25799c);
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
                                            C6420a.m4536d("crashsdk", "Unknown async runnable: " + toString());
                                            if (!f25797a) {
                                                throw new AssertionError();
                                            }
                                            return;
                                    }
                            }
                            C6432e.m4299a(i, this.f25799c);
                            return;
                    }
            }
        }
    }

    public String toString() {
        return super.toString() + "@action_" + this.f25798b;
    }
}
