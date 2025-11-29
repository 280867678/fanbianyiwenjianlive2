package com.android.volley.toolbox;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.C3138k;

/* loaded from: classes2.dex */
public class NetworkImageView extends ImageView {

    /* renamed from: a */
    private String f9352a;

    /* renamed from: b */
    private int f9353b;

    /* renamed from: c */
    private int f9354c;

    /* renamed from: d */
    private C3138k f9355d;

    /* renamed from: e */
    private C3138k.C3145c f9356e;

    public NetworkImageView(Context context) {
        this(context, null);
    }

    public NetworkImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NetworkImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setImageUrl(String str, C3138k kVar) {
        this.f9352a = str;
        this.f9355d = kVar;
        m61689a(false);
    }

    public void setDefaultImageResId(int i) {
        this.f9353b = i;
    }

    public void setErrorImageResId(int i) {
        this.f9354c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void m61689a(boolean r8) {
        /*
            r7 = this;
            int r0 = r7.getWidth()
            int r1 = r7.getHeight()
            android.view.ViewGroup$LayoutParams r2 = r7.getLayoutParams()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L26
            android.view.ViewGroup$LayoutParams r2 = r7.getLayoutParams()
            int r2 = r2.width
            r5 = -2
            if (r2 != r5) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            android.view.ViewGroup$LayoutParams r6 = r7.getLayoutParams()
            int r6 = r6.height
            if (r6 != r5) goto L27
            r5 = 1
            goto L28
        L26:
            r2 = 0
        L27:
            r5 = 0
        L28:
            if (r2 == 0) goto L2d
            if (r5 == 0) goto L2d
            goto L2e
        L2d:
            r3 = 0
        L2e:
            if (r0 != 0) goto L35
            if (r1 != 0) goto L35
            if (r3 != 0) goto L35
            return
        L35:
            java.lang.String r3 = r7.f9352a
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L4b
            com.android.volley.toolbox.k$c r8 = r7.f9356e
            if (r8 == 0) goto L47
            r8.m61614a()
            r8 = 0
            r7.f9356e = r8
        L47:
            r7.m61691a()
            return
        L4b:
            com.android.volley.toolbox.k$c r3 = r7.f9356e
            if (r3 == 0) goto L6c
            java.lang.String r3 = r3.m61610c()
            if (r3 == 0) goto L6c
            com.android.volley.toolbox.k$c r3 = r7.f9356e
            java.lang.String r3 = r3.m61610c()
            java.lang.String r6 = r7.f9352a
            boolean r3 = r3.equals(r6)
            if (r3 == 0) goto L64
            return
        L64:
            com.android.volley.toolbox.k$c r3 = r7.f9356e
            r3.m61614a()
            r7.m61691a()
        L6c:
            if (r2 == 0) goto L6f
            r0 = 0
        L6f:
            if (r5 == 0) goto L72
            r1 = 0
        L72:
            com.android.volley.toolbox.k r2 = r7.f9355d
            java.lang.String r3 = r7.f9352a
            com.android.volley.toolbox.NetworkImageView$1 r4 = new com.android.volley.toolbox.NetworkImageView$1
            r4.<init>(r8)
            com.android.volley.toolbox.k$c r8 = r2.m61627a(r3, r4, r0, r1)
            r7.f9356e = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.volley.toolbox.NetworkImageView.m61689a(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.volley.toolbox.NetworkImageView$1 */
    /* loaded from: classes2.dex */
    public class C31201 implements C3138k.AbstractC3146d {

        /* renamed from: a */
        final /* synthetic */ boolean f9357a;

        C31201(boolean z) {
            this.f9357a = z;
        }

        @Override // com.android.volley.C3112j.AbstractC3113a
        /* renamed from: a */
        public void mo61590a(VolleyError volleyError) {
            if (NetworkImageView.this.f9354c != 0) {
                NetworkImageView networkImageView = NetworkImageView.this;
                networkImageView.setImageResource(networkImageView.f9354c);
            }
        }

        @Override // com.android.volley.toolbox.C3138k.AbstractC3146d
        /* renamed from: a */
        public void mo61609a(final C3138k.C3145c cVar, boolean z) {
            if (z && this.f9357a) {
                NetworkImageView.this.post(new Runnable() { // from class: com.android.volley.toolbox.NetworkImageView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C31201.this.mo61609a(cVar, false);
                    }
                });
            } else if (cVar.m61611b() != null) {
                NetworkImageView.this.setImageBitmap(cVar.m61611b());
            } else if (NetworkImageView.this.f9353b != 0) {
                NetworkImageView networkImageView = NetworkImageView.this;
                networkImageView.setImageResource(networkImageView.f9353b);
            }
        }
    }

    /* renamed from: a */
    private void m61691a() {
        int i = this.f9353b;
        if (i != 0) {
            setImageResource(i);
        } else {
            setImageBitmap(null);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m61689a(true);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        C3138k.C3145c cVar = this.f9356e;
        if (cVar != null) {
            cVar.m61614a();
            setImageBitmap(null);
            this.f9356e = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }
}
