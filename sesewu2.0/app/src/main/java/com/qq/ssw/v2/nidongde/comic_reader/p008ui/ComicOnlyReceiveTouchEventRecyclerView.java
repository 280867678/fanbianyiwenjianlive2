package com.qq.ssw.v2.nidongde.comic_reader.p008ui;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.qq.ssw6.R;
import tencent.p348ke.C2896c;
import tencent.p348ke.C2900h;
import tencent.p703vs.C5964j;

/* renamed from: com.qq.ssw.v2.nidongde.comic_reader.ui.ComicOnlyReceiveTouchEventRecyclerView */
/* loaded from: classes.dex */
public class ComicOnlyReceiveTouchEventRecyclerView extends RecyclerView {

    /* renamed from: a */
    public int f2725a;

    /* renamed from: b */
    public float f2726b;

    /* renamed from: c */
    public float f2727c;

    /* renamed from: d */
    public float f2728d;

    /* renamed from: e */
    public float f2729e;

    /* renamed from: f */
    public AbstractC0480a f2730f;

    /* renamed from: com.qq.ssw.v2.nidongde.comic_reader.ui.ComicOnlyReceiveTouchEventRecyclerView$a */
    /* loaded from: classes.dex */
    public interface AbstractC0480a {
    }

    public ComicOnlyReceiveTouchEventRecyclerView(Context context) {
        this(context, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int i5 = i / 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC0480a aVar;
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = true;
            if (action == 1) {
                this.f2728d = motionEvent.getX();
                this.f2729e = motionEvent.getY();
                if (Math.abs(this.f2728d - this.f2726b) > this.f2725a) {
                    this.f2726b = -1.0f;
                }
                if (Math.abs(this.f2729e - this.f2727c) > this.f2725a) {
                    this.f2726b = -1.0f;
                }
                if (!(this.f2726b == -1.0f || (aVar = this.f2730f) == null)) {
                    C2900h hVar = ((C2896c) aVar).f12798a;
                    int i = C2900h.f12802o0;
                    C5964j.m2153e(hVar, "this$0");
                    Log.d("ComicReaderFragment", C5964j.m2149i("dirctory transX ", Float.valueOf(((RecyclerView) hVar.m7365e1(R.id.comic_directory)).getTranslationX())));
                    if (((RecyclerView) hVar.m7365e1(R.id.comic_directory)).getTranslationX() != 0.0f) {
                        z = false;
                    }
                    if (z) {
                        hVar.m7364f1();
                    }
                }
            }
        } else {
            this.f2726b = motionEvent.getX();
            this.f2727c = motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setITouchCallBack(AbstractC0480a aVar) {
        this.f2730f = aVar;
    }

    public ComicOnlyReceiveTouchEventRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ComicOnlyReceiveTouchEventRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2726b = -1.0f;
        this.f2727c = -1.0f;
        this.f2728d = -1.0f;
        this.f2729e = -1.0f;
        this.f2725a = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
