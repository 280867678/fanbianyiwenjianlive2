package com.one.tomato.thirdpart.recyclerview;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.one.fq.ad.R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;

/* loaded from: classes.dex */
public class PullToRefreshFooter extends LinearLayout implements um {
    private RelativeLayout a;
    protected boolean b = false;
    protected SpinnerStyle c = SpinnerStyle.Translate;

    /* loaded from: classes.dex */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = new int[RefreshState.values().length];

        static {
            try {
                a[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.LoadFinish.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public PullToRefreshFooter(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.recyclerview_pulltorefresh_footer, this);
        this.a = (RelativeLayout) inflate.findViewById(R.id.bottom_load_more);
        RelativeLayout relativeLayout = (RelativeLayout) inflate.findViewById(R.id.bottom_no_data);
    }

    @Override // defpackage.wm
    public void a(float f, int i, int i2) {
    }

    @Override // defpackage.wm
    public void a(@NonNull xm xmVar, int i, int i2) {
    }

    @Override // defpackage.wm
    public void a(@NonNull ym ymVar, int i, int i2) {
    }

    @Override // defpackage.wm
    public void a(boolean z, float f, int i, int i2, int i3) {
    }

    @Override // defpackage.wm
    public boolean a() {
        return false;
    }

    @Override // defpackage.wm
    public void b(ym ymVar, int i, int i2) {
    }

    @Override // defpackage.wm
    @NonNull
    public SpinnerStyle getSpinnerStyle() {
        return this.c;
    }

    @Override // defpackage.wm
    @NonNull
    public View getView() {
        return this;
    }

    @Override // defpackage.wm
    public void setPrimaryColors(int... iArr) {
    }

    @Override // defpackage.um
    public boolean a(boolean z) {
        this.b = z;
        if (this.b) {
            this.a.setVisibility(8);
            return true;
        }
        this.a.setVisibility(0);
        return true;
    }

    public PullToRefreshFooter(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    @Override // defpackage.wm
    public int a(@NonNull ym ymVar, boolean z) {
        if (this.b) {
            this.a.setVisibility(8);
        } else {
            this.a.setVisibility(0);
        }
        return 0;
    }

    public PullToRefreshFooter(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    @Override // defpackage.fn
    public void a(ym ymVar, RefreshState refreshState, RefreshState refreshState2) {
        if (!this.b) {
            switch (a.a[refreshState2.ordinal()]) {
                case 1:
                    this.a.setVisibility(8);
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                    this.a.setVisibility(0);
                    return;
                case 6:
                    this.a.setVisibility(8);
                    return;
                default:
                    return;
            }
        }
    }
}
