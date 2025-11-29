package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* renamed from: com.google.android.flexbox.a */
/* loaded from: classes.dex */
interface AbstractC4625a {
    /* renamed from: b */
    void mo15990b(View view, int i, int i2, C4627c c4627c);

    /* renamed from: c */
    void mo15991c(C4627c c4627c);

    /* renamed from: d */
    View mo15993d(int i);

    /* renamed from: e */
    int mo15994e(int i, int i2, int i3);

    /* renamed from: f */
    void mo15995f(int i, View view);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<C4627c> getFlexLinesInternal();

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
    View mo16013h(int i);

    /* renamed from: i */
    int mo16014i(View view, int i, int i2);

    /* renamed from: j */
    int mo16015j(int i, int i2, int i3);

    /* renamed from: k */
    boolean mo16016k();

    /* renamed from: l */
    int mo16017l(View view);

    void setFlexLines(List<C4627c> list);
}
