package com.p385uc.crashsdk.p386a;

import com.p385uc.crashsdk.C6761a;
import com.p385uc.crashsdk.C6771b;
import com.p385uc.crashsdk.C6774e;
import com.p385uc.crashsdk.C6779f;

/* renamed from: com.uc.crashsdk.a.e */
/* loaded from: classes.dex */
public class RunnableC6766e implements Runnable {

    /* renamed from: a */
    static final /* synthetic */ boolean f26555a = true;

    /* renamed from: b */
    private final int f26556b;

    /* renamed from: c */
    private final Object[] f26557c;

    public RunnableC6766e(int i) {
        this.f26556b = i;
        this.f26557c = null;
    }

    public RunnableC6766e(int i, Object[] objArr) {
        this.f26556b = i;
        this.f26557c = objArr;
    }

    /* renamed from: a */
    public final boolean m4637a() {
        int i = this.f26556b;
        if (i == 451 || i == 452) {
            return C6774e.m4394b(i, this.f26557c);
        }
        switch (i) {
            case 351:
            case 352:
            case 353:
            case 354:
                return C6769h.m4572b(i, this.f26557c);
            default:
                switch (i) {
                    case 751:
                    case 752:
                    case 753:
                    case 754:
                    case 755:
                    case 756:
                        return C6779f.m4307a(i, this.f26557c);
                    default:
                        C6762a.m4665d("crashsdk", "Unknown sync runnable: " + toString());
                        if (!f26555a) {
                            throw new AssertionError();
                        }
                        return false;
                }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.f26556b;
        if (i == 10) {
            C6767f.m4632a(i, this.f26557c);
        } else if (i == 500) {
            C6765d.m4646a(i);
        } else if (i == 700) {
            C6779f.m4295b(i);
        } else if (i == 800) {
            C6768g.m4626a(i);
        } else if (i == 201 || i == 202) {
            C6761a.m4706a(i);
        } else {
            switch (i) {
                case 100:
                case 101:
                case 102:
                case 103:
                case 104:
                    C6771b.m4514a(i);
                    return;
                default:
                    switch (i) {
                        case 301:
                        case 302:
                        case 303:
                            C6769h.m4588a(i, this.f26557c);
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
                                            C6762a.m4665d("crashsdk", "Unknown async runnable: " + toString());
                                            if (!f26555a) {
                                                throw new AssertionError();
                                            }
                                            return;
                                    }
                            }
                            C6774e.m4428a(i, this.f26557c);
                            return;
                    }
            }
        }
    }

    public String toString() {
        return super.toString() + "@action_" + this.f26556b;
    }
}
