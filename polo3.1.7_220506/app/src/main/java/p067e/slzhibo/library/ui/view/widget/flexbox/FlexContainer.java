package p067e.slzhibo.library.ui.view.widget.flexbox;

import android.view.View;
import java.util.List;

/* renamed from: e.t.a.h.f.k.p.a */
/* loaded from: classes2.dex */
public interface FlexContainer {
    /* renamed from: a */
    int mo2214a(int i, int i2, int i3);

    /* renamed from: a */
    int mo2212a(View view);

    /* renamed from: a */
    int mo2211a(View view, int i, int i2);

    /* renamed from: a */
    View mo2215a(int i);

    /* renamed from: a */
    void mo2213a(int i, View view);

    /* renamed from: a */
    void mo2210a(View view, int i, int i2, FlexLine bVar);

    /* renamed from: a */
    void mo2209a(FlexLine bVar);

    /* renamed from: a */
    boolean mo2216a();

    /* renamed from: b */
    int mo2207b(int i, int i2, int i3);

    /* renamed from: b */
    View mo2208b(int i);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<FlexLine> getFlexLinesInternal();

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

    void setFlexLines(List<FlexLine> list);
}
