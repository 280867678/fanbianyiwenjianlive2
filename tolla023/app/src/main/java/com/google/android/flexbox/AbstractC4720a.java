package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* renamed from: com.google.android.flexbox.a */
/* loaded from: classes.dex */
interface AbstractC4720a {
    /* renamed from: b */
    void mo11522b(View view, int i, int i2, C4722c c4722c);

    /* renamed from: c */
    void mo11521c(C4722c c4722c);

    /* renamed from: d */
    View mo11520d(int i);

    /* renamed from: e */
    int mo11519e(int i, int i2, int i3);

    /* renamed from: f */
    void mo11518f(int i, View view);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<C4722c> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    /* renamed from: h */
    View mo11517h(int i);

    /* renamed from: i */
    int mo11516i(View view, int i, int i2);

    /* renamed from: j */
    int mo11515j(int i, int i2, int i3);

    /* renamed from: k */
    boolean mo11514k();

    /* renamed from: l */
    int mo11513l(View view);

    void setFlexLines(List<C4722c> list);
}
