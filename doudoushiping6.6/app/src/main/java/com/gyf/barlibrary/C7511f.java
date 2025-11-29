package com.gyf.barlibrary;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;

/* renamed from: com.gyf.barlibrary.f */
/* loaded from: classes4.dex */
public class C7511f {

    /* renamed from: a */
    private Activity f25079a;

    /* renamed from: b */
    private Window f25080b;

    /* renamed from: c */
    private View f25081c;

    /* renamed from: d */
    private View f25082d;

    /* renamed from: e */
    private View f25083e;

    /* renamed from: f */
    private C7503b f25084f;

    /* renamed from: g */
    private int f25085g;

    /* renamed from: h */
    private int f25086h;

    /* renamed from: i */
    private int f25087i;

    /* renamed from: j */
    private int f25088j;

    /* renamed from: k */
    private int f25089k;

    /* renamed from: l */
    private int f25090l;

    /* renamed from: m */
    private int f25091m;

    /* renamed from: n */
    private int f25092n;

    /* renamed from: o */
    private boolean f25093o;

    /* renamed from: p */
    private ViewTreeObserver.OnGlobalLayoutListener f25094p;

    private C7511f(Activity activity) {
        this(activity, ((FrameLayout) activity.getWindow().getDecorView().findViewById(16908290)).getChildAt(0));
    }

    private C7511f(Activity activity, View view) {
        this(activity, null, "", view);
    }

    private C7511f(Activity activity, Dialog dialog, String str) {
        this(activity, dialog, str, dialog.getWindow().findViewById(16908290));
    }

    private C7511f(Activity activity, Dialog dialog, String str, View view) {
        C7503b bVar;
        this.f25094p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.gyf.barlibrary.f.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int i;
                int i2;
                int height;
                int i3;
                if (C7511f.this.f25093o) {
                    Rect rect = new Rect();
                    C7511f.this.f25081c.getWindowVisibleDisplayFrame(rect);
                    boolean z = true;
                    if (C7511f.this.f25084f.f25018H) {
                        int height2 = (C7511f.this.f25082d.getHeight() - rect.bottom) - C7511f.this.f25092n;
                        if (C7511f.this.f25084f.f25020J != null) {
                            if (height2 <= C7511f.this.f25092n) {
                                z = false;
                            }
                            C7511f.this.f25084f.f25020J.m44870a(z, height2);
                        }
                    } else if (C7511f.this.f25083e != null) {
                        if (C7511f.this.f25084f.f25044w) {
                            height = C7511f.this.f25082d.getHeight() + C7511f.this.f25090l + C7511f.this.f25091m;
                            i3 = rect.bottom;
                        } else if (C7511f.this.f25084f.f25035n) {
                            height = C7511f.this.f25082d.getHeight() + C7511f.this.f25090l;
                            i3 = rect.bottom;
                        } else {
                            height = C7511f.this.f25082d.getHeight();
                            i3 = rect.bottom;
                        }
                        int i4 = height - i3;
                        int i5 = C7511f.this.f25084f.f25026e ? i4 - C7511f.this.f25092n : i4;
                        if (C7511f.this.f25084f.f25026e && i4 == C7511f.this.f25092n) {
                            i4 -= C7511f.this.f25092n;
                        }
                        if (i5 != C7511f.this.f25089k) {
                            C7511f.this.f25082d.setPadding(C7511f.this.f25085g, C7511f.this.f25086h, C7511f.this.f25087i, i4 + C7511f.this.f25088j);
                            C7511f.this.f25089k = i5;
                            if (C7511f.this.f25084f.f25020J != null) {
                                if (i5 <= C7511f.this.f25092n) {
                                    z = false;
                                }
                                C7511f.this.f25084f.f25020J.m44870a(z, i5);
                            }
                        }
                    } else {
                        int height3 = C7511f.this.f25082d.getHeight() - rect.bottom;
                        if (!C7511f.this.f25084f.f25015E || !C7511f.this.f25084f.f25016F) {
                            i = height3;
                        } else {
                            if (Build.VERSION.SDK_INT == 19 || C7513g.m44877f()) {
                                i2 = C7511f.this.f25092n;
                            } else if (!C7511f.this.f25084f.f25026e) {
                                i = height3;
                                if (C7511f.this.f25084f.f25026e && height3 == C7511f.this.f25092n) {
                                    height3 -= C7511f.this.f25092n;
                                }
                            } else {
                                i2 = C7511f.this.f25092n;
                            }
                            i = height3 - i2;
                            if (C7511f.this.f25084f.f25026e) {
                                height3 -= C7511f.this.f25092n;
                            }
                        }
                        if (i != C7511f.this.f25089k) {
                            if (C7511f.this.f25084f.f25044w) {
                                C7511f.this.f25082d.setPadding(0, C7511f.this.f25090l + C7511f.this.f25091m, 0, height3);
                            } else if (C7511f.this.f25084f.f25035n) {
                                C7511f.this.f25082d.setPadding(0, C7511f.this.f25090l, 0, height3);
                            } else {
                                C7511f.this.f25082d.setPadding(0, 0, 0, height3);
                            }
                            C7511f.this.f25089k = i;
                            if (C7511f.this.f25084f.f25020J != null) {
                                if (i <= C7511f.this.f25092n) {
                                    z = false;
                                }
                                C7511f.this.f25084f.f25020J.m44870a(z, i);
                            }
                        }
                    }
                }
            }
        };
        this.f25079a = activity;
        this.f25080b = dialog != null ? dialog.getWindow() : activity.getWindow();
        this.f25081c = this.f25080b.getDecorView();
        this.f25082d = view == null ? this.f25080b.getDecorView().findViewById(16908290) : view;
        if (dialog != null) {
            bVar = C7506e.m45028a(activity, dialog, str).m44939i();
        } else {
            bVar = C7506e.m45029a(activity).m44939i();
        }
        this.f25084f = bVar;
        if (this.f25084f == null) {
            throw new IllegalArgumentException("先使用ImmersionBar初始化");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
    private C7511f(Activity activity, Window window) {
        this.f25094p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.gyf.barlibrary.f.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int i;
                int i2;
                int height;
                int i3;
                if (C7511f.this.f25093o) {
                    Rect rect = new Rect();
                    C7511f.this.f25081c.getWindowVisibleDisplayFrame(rect);
                    boolean z = true;
                    if (C7511f.this.f25084f.f25018H) {
                        int height2 = (C7511f.this.f25082d.getHeight() - rect.bottom) - C7511f.this.f25092n;
                        if (C7511f.this.f25084f.f25020J != null) {
                            if (height2 <= C7511f.this.f25092n) {
                                z = false;
                            }
                            C7511f.this.f25084f.f25020J.m44870a(z, height2);
                        }
                    } else if (C7511f.this.f25083e != null) {
                        if (C7511f.this.f25084f.f25044w) {
                            height = C7511f.this.f25082d.getHeight() + C7511f.this.f25090l + C7511f.this.f25091m;
                            i3 = rect.bottom;
                        } else if (C7511f.this.f25084f.f25035n) {
                            height = C7511f.this.f25082d.getHeight() + C7511f.this.f25090l;
                            i3 = rect.bottom;
                        } else {
                            height = C7511f.this.f25082d.getHeight();
                            i3 = rect.bottom;
                        }
                        int i4 = height - i3;
                        int i5 = C7511f.this.f25084f.f25026e ? i4 - C7511f.this.f25092n : i4;
                        if (C7511f.this.f25084f.f25026e && i4 == C7511f.this.f25092n) {
                            i4 -= C7511f.this.f25092n;
                        }
                        if (i5 != C7511f.this.f25089k) {
                            C7511f.this.f25082d.setPadding(C7511f.this.f25085g, C7511f.this.f25086h, C7511f.this.f25087i, i4 + C7511f.this.f25088j);
                            C7511f.this.f25089k = i5;
                            if (C7511f.this.f25084f.f25020J != null) {
                                if (i5 <= C7511f.this.f25092n) {
                                    z = false;
                                }
                                C7511f.this.f25084f.f25020J.m44870a(z, i5);
                            }
                        }
                    } else {
                        int height3 = C7511f.this.f25082d.getHeight() - rect.bottom;
                        if (!C7511f.this.f25084f.f25015E || !C7511f.this.f25084f.f25016F) {
                            i = height3;
                        } else {
                            if (Build.VERSION.SDK_INT == 19 || C7513g.m44877f()) {
                                i2 = C7511f.this.f25092n;
                            } else if (!C7511f.this.f25084f.f25026e) {
                                i = height3;
                                if (C7511f.this.f25084f.f25026e && height3 == C7511f.this.f25092n) {
                                    height3 -= C7511f.this.f25092n;
                                }
                            } else {
                                i2 = C7511f.this.f25092n;
                            }
                            i = height3 - i2;
                            if (C7511f.this.f25084f.f25026e) {
                                height3 -= C7511f.this.f25092n;
                            }
                        }
                        if (i != C7511f.this.f25089k) {
                            if (C7511f.this.f25084f.f25044w) {
                                C7511f.this.f25082d.setPadding(0, C7511f.this.f25090l + C7511f.this.f25091m, 0, height3);
                            } else if (C7511f.this.f25084f.f25035n) {
                                C7511f.this.f25082d.setPadding(0, C7511f.this.f25090l, 0, height3);
                            } else {
                                C7511f.this.f25082d.setPadding(0, 0, 0, height3);
                            }
                            C7511f.this.f25089k = i;
                            if (C7511f.this.f25084f.f25020J != null) {
                                if (i <= C7511f.this.f25092n) {
                                    z = false;
                                }
                                C7511f.this.f25084f.f25020J.m44870a(z, i);
                            }
                        }
                    }
                }
            }
        };
        this.f25079a = activity;
        this.f25080b = window;
        this.f25081c = this.f25080b.getDecorView();
        FrameLayout frameLayout = (FrameLayout) this.f25081c.findViewById(16908290);
        this.f25083e = frameLayout.getChildAt(0);
        ?? r3 = this.f25083e;
        this.f25082d = r3 != 0 ? r3 : frameLayout;
        this.f25085g = this.f25082d.getPaddingLeft();
        this.f25086h = this.f25082d.getPaddingTop();
        this.f25087i = this.f25082d.getPaddingRight();
        this.f25088j = this.f25082d.getPaddingBottom();
        C7502a aVar = new C7502a(this.f25079a);
        this.f25090l = aVar.m45056b();
        this.f25092n = aVar.m45050e();
        this.f25091m = aVar.m45053c();
        this.f25093o = aVar.m45060a();
    }

    /* renamed from: a */
    public static C7511f m44905a(Activity activity) {
        return new C7511f(activity);
    }

    /* renamed from: a */
    public static C7511f m44902a(Activity activity, View view) {
        return new C7511f(activity, view);
    }

    /* renamed from: a */
    public static C7511f m44904a(Activity activity, Dialog dialog, String str) {
        return new C7511f(activity, dialog, str);
    }

    /* renamed from: a */
    public static C7511f m44903a(Activity activity, Dialog dialog, String str, View view) {
        return new C7511f(activity, dialog, str, view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static C7511f m44901a(Activity activity, Window window) {
        return new C7511f(activity, window);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m44900a(C7503b bVar) {
        this.f25084f = bVar;
    }

    /* renamed from: a */
    public void m44907a() {
        m44906a(18);
    }

    /* renamed from: a */
    public void m44906a(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f25080b.setSoftInputMode(i);
            this.f25081c.getViewTreeObserver().addOnGlobalLayoutListener(this.f25094p);
        }
    }

    /* renamed from: b */
    public void m44897b() {
        m44896b(18);
    }

    /* renamed from: b */
    public void m44896b(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f25080b.setSoftInputMode(i);
            this.f25081c.getViewTreeObserver().removeOnGlobalLayoutListener(this.f25094p);
        }
    }
}
