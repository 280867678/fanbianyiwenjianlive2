package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* renamed from: com.google.android.flexbox.a */
/* loaded from: classes.dex */
interface AbstractC4647a {
    /* renamed from: b */
    void mo10612b(View view, int i, int i2, C4649c c4649c);

    /* renamed from: c */
    void mo10611c(C4649c c4649c);

    /* renamed from: d */
    View mo10610d(int i);

    /* renamed from: e */
    int mo10609e(int i, int i2, int i3);

    /* renamed from: f */
    void mo10608f(int i, View view);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<C4649c> getFlexLinesInternal();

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
    View mo10607h(int i);

    /* renamed from: i */
    int mo10606i(View view, int i, int i2);

    /* renamed from: j */
    int mo10605j(int i, int i2, int i3);

    /* renamed from: k */
    boolean mo10604k();

    /* renamed from: l */
    int mo10603l(View view);

    void setFlexLines(List<C4649c> list);
}
