package com.wasai.openlive.p444ui;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.openlive.p442b.StatsData;
import com.wasai.openlive.p442b.StatsManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.openlive.ui.VideoGridContainer */
/* loaded from: classes2.dex */
public class VideoGridContainer extends RelativeLayout implements Runnable {

    /* renamed from: a */
    private SparseArray<ViewGroup> f23626a = new SparseArray<>(4);

    /* renamed from: b */
    private List<Integer> f23627b = new ArrayList(4);

    /* renamed from: c */
    private StatsManager f23628c;

    /* renamed from: d */
    private Handler f23629d;

    /* renamed from: e */
    private int f23630e;

    public VideoGridContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3265a();
    }

    /* renamed from: a */
    private void m3265a() {
        setBackgroundResource(R.drawable.live_room_bg);
        this.f23630e = getResources().getDimensionPixelSize(R.dimen.live_stat_margin_bottom);
        this.f23629d = new Handler(getContext().getMainLooper());
    }

    public void setStatsManager(StatsManager dVar) {
        this.f23628c = dVar;
    }

    /* renamed from: a */
    public void m3263a(int i, SurfaceView surfaceView, boolean z) {
        int i2;
        if (surfaceView != null) {
            if (z) {
                if (this.f23627b.contains(0)) {
                    this.f23627b.remove((Object) 0);
                    this.f23626a.remove(0);
                }
                if (this.f23627b.size() == 4) {
                    this.f23627b.remove(0);
                    this.f23626a.remove(0);
                }
                i2 = 0;
            } else {
                if (this.f23627b.contains(Integer.valueOf(i))) {
                    this.f23627b.remove(Integer.valueOf(i));
                    this.f23626a.remove(i);
                }
                i2 = this.f23627b.size() < 4 ? i : -1;
            }
            if (i2 == 0) {
                this.f23627b.add(0, Integer.valueOf(i));
            } else {
                this.f23627b.add(Integer.valueOf(i));
            }
            if (i2 != -1) {
                this.f23626a.append(i, m3261a(surfaceView));
                StatsManager dVar = this.f23628c;
                if (dVar != null) {
                    dVar.m3277a(i, z);
                    if (this.f23628c.m3279a()) {
                        this.f23629d.removeCallbacks(this);
                        this.f23629d.postDelayed(this, 2000L);
                    }
                }
                m3260b();
            }
        }
    }

    /* renamed from: a */
    private ViewGroup m3261a(SurfaceView surfaceView) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(surfaceView.hashCode());
        relativeLayout.addView(surfaceView, new RelativeLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(getContext());
        textView.setId(relativeLayout.hashCode());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12, -1);
        layoutParams.bottomMargin = this.f23630e;
        layoutParams.leftMargin = 34;
        textView.setTextColor(-1);
        textView.setTextSize(10.0f);
        relativeLayout.addView(textView, layoutParams);
        return relativeLayout;
    }

    /* renamed from: a */
    public void m3262a(int i, boolean z) {
        if (z && this.f23627b.contains(0)) {
            this.f23627b.remove((Object) 0);
            this.f23626a.remove(0);
        } else if (this.f23627b.contains(Integer.valueOf(i))) {
            this.f23627b.remove(Integer.valueOf(i));
            this.f23626a.remove(i);
        }
        this.f23628c.m3278a(i);
        m3260b();
        if (getChildCount() == 0) {
            this.f23629d.removeCallbacks(this);
        }
    }

    /* renamed from: b */
    private void m3260b() {
        removeAllViews();
        m3264a(this.f23627b.size());
    }

    /* renamed from: a */
    private void m3264a(int i) {
        RelativeLayout.LayoutParams[] b = m3259b(i);
        for (int i2 = 0; i2 < i; i2++) {
            addView(this.f23626a.get(this.f23627b.get(i2).intValue()), b[i2]);
        }
    }

    /* renamed from: b */
    private RelativeLayout.LayoutParams[] m3259b(int i) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        RelativeLayout.LayoutParams[] layoutParamsArr = new RelativeLayout.LayoutParams[i];
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                layoutParamsArr[0] = new RelativeLayout.LayoutParams(-1, -1);
                layoutParamsArr[0].addRule(10, -1);
                layoutParamsArr[0].addRule(9, -1);
            } else if (i2 == 1) {
                layoutParamsArr[1] = new RelativeLayout.LayoutParams(measuredWidth, measuredHeight / 2);
                layoutParamsArr[0].height = layoutParamsArr[1].height;
                layoutParamsArr[1].addRule(3, this.f23626a.get(this.f23627b.get(0).intValue()).getId());
                layoutParamsArr[1].addRule(9, -1);
            } else if (i2 == 2) {
                layoutParamsArr[i2] = new RelativeLayout.LayoutParams(measuredWidth / 2, measuredHeight / 2);
                int i3 = i2 - 1;
                layoutParamsArr[i3].width = layoutParamsArr[i2].width;
                layoutParamsArr[i2].addRule(1, this.f23626a.get(this.f23627b.get(i3).intValue()).getId());
                layoutParamsArr[i2].addRule(6, this.f23626a.get(this.f23627b.get(i3).intValue()).getId());
            } else if (i2 == 3) {
                int i4 = measuredWidth / 2;
                layoutParamsArr[i2] = new RelativeLayout.LayoutParams(i4, measuredHeight / 2);
                layoutParamsArr[0].width = i4;
                layoutParamsArr[1].addRule(3, 0);
                layoutParamsArr[1].addRule(9, 0);
                layoutParamsArr[1].addRule(1, this.f23626a.get(this.f23627b.get(0).intValue()).getId());
                layoutParamsArr[1].addRule(10, -1);
                layoutParamsArr[2].addRule(9, -1);
                layoutParamsArr[2].addRule(1, 0);
                layoutParamsArr[2].addRule(6, 0);
                layoutParamsArr[2].addRule(3, this.f23626a.get(this.f23627b.get(0).intValue()).getId());
                layoutParamsArr[3].addRule(3, this.f23626a.get(this.f23627b.get(1).intValue()).getId());
                layoutParamsArr[3].addRule(1, this.f23626a.get(this.f23627b.get(2).intValue()).getId());
            }
        }
        return layoutParamsArr;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m3258c();
    }

    /* renamed from: c */
    private void m3258c() {
        removeAllViews();
        this.f23626a.clear();
        this.f23627b.clear();
        this.f23629d.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        StatsManager dVar = this.f23628c;
        if (dVar != null && dVar.m3279a()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                RelativeLayout relativeLayout = (RelativeLayout) getChildAt(i);
                TextView textView = (TextView) relativeLayout.findViewById(relativeLayout.hashCode());
                if (textView != null) {
                    StatsData b = this.f23628c.m3274b(this.f23627b.get(i).intValue());
                    String obj = b != null ? b.toString() : null;
                    if (obj != null) {
                        textView.setText(obj);
                    }
                }
            }
            this.f23629d.postDelayed(this, 2000L);
        }
    }
}
