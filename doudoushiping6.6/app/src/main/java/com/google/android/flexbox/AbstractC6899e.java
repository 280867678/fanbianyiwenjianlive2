package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* renamed from: com.google.android.flexbox.e */
/* loaded from: classes4.dex */
interface AbstractC6899e {

    /* renamed from: a */
    public static final int f22957a = -1;

    /* renamed from: a */
    int mo47169a(int i, int i2, int i3);

    /* renamed from: a */
    int mo47167a(View view);

    /* renamed from: a */
    int mo47166a(View view, int i, int i2);

    /* renamed from: a */
    View mo47170a(int i);

    /* renamed from: a */
    void mo47168a(int i, View view);

    /* renamed from: a */
    void mo47165a(View view, int i, int i2, C6901g gVar);

    /* renamed from: a */
    void mo47164a(C6901g gVar);

    /* renamed from: a */
    boolean mo47171a();

    void addView(View view);

    void addView(View view, int i);

    /* renamed from: b */
    int mo47162b(int i, int i2, int i3);

    /* renamed from: b */
    View mo47163b(int i);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<C6901g> getFlexLines();

    List<C6901g> getFlexLinesInternal();

    int getFlexWrap();

    int getJustifyContent();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void removeAllViews();

    void removeViewAt(int i);

    void setAlignContent(int i);

    void setAlignItems(int i);

    void setFlexDirection(int i);

    void setFlexLines(List<C6901g> list);

    void setFlexWrap(int i);

    void setJustifyContent(int i);

    void setMaxLine(int i);
}
