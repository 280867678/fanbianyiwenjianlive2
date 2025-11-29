package com.beloo.widget.chipslayoutmanager.p116a;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.ac */
/* loaded from: classes.dex */
public class RTLRowStrategyFactory implements IRowStrategyFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategyFactory
    /* renamed from: a */
    public IRowStrategy mo28396a(int i) {
        if (i == 2) {
            return new RTLRowFillStrategy();
        }
        switch (i) {
            case 4:
                return new RTLRowFillSpaceStrategy();
            case 5:
                return new RTLRowFillSpaceCenterStrategy();
            case 6:
                return new RTLRowFillSpaceCenterDenseStrategy();
            default:
                return new EmptyRowStrategy();
        }
    }
}
