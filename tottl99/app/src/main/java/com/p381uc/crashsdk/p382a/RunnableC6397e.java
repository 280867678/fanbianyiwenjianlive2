package com.p381uc.crashsdk.p382a;

import com.p381uc.crashsdk.C6392a;
import com.p381uc.crashsdk.C6402b;
import com.p381uc.crashsdk.C6405e;
import com.p381uc.crashsdk.C6410f;

/* renamed from: com.uc.crashsdk.a.e */
/* loaded from: classes.dex */
public class RunnableC6397e implements Runnable {

    /* renamed from: a */
    static final /* synthetic */ boolean f23640a = true;

    /* renamed from: b */
    private final int f23641b;

    /* renamed from: c */
    private final Object[] f23642c;

    public RunnableC6397e(int i) {
        this.f23641b = i;
        this.f23642c = null;
    }

    public RunnableC6397e(int i, Object[] objArr) {
        this.f23641b = i;
        this.f23642c = objArr;
    }

    /* renamed from: a */
    public final boolean mo23362a() {
        int i = this.f23641b;
        if (i == 451 || i == 452) {
            return C6405e.m27848b(i, this.f23642c);
        }
        switch (i) {
            case 351:
            case 352:
            case 353:
            case 354:
                return C6400h.m27664b(i, this.f23642c);
            default:
                switch (i) {
                    case 751:
                    case 752:
                    case 753:
                    case 754:
                    case 755:
                    case 756:
                        return C6410f.m27932a(i, this.f23642c);
                    default:
                        C6393a.m27568d("crashsdk", "Unknown sync runnable: " + toString());
                        if (!f23640a) {
                            throw new AssertionError();
                        }
                        return false;
                }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.f23641b;
        if (i == 10) {
            C6398f.m27599a(i, this.f23642c);
        } else if (i == 500) {
            C6396d.m27588a(i);
        } else if (i == 700) {
            C6410f.m27939b(i);
        } else if (i == 800) {
            C6399g.m27612a(i);
        } else if (i == 201 || i == 202) {
            C6392a.m27533a(i);
        } else {
            switch (i) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                    C6402b.m27721a(i);
                    return;
                default:
                    switch (i) {
                        case 301:
                        case 302:
                        case 303:
                            C6400h.m27648a(i, this.f23642c);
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
                                            C6393a.m27568d("crashsdk", "Unknown async runnable: " + toString());
                                            if (!f23640a) {
                                                throw new AssertionError();
                                            }
                                            return;
                                    }
                            }
                            C6405e.m27813a(i, this.f23642c);
                            return;
                    }
            }
        }
    }

    public String toString() {
        return super.toString() + "@action_" + this.f23641b;
    }
}
