package com.beloo.widget.chipslayoutmanager.p116a;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.w */
/* loaded from: classes.dex */
public class LTRRowStrategyFactory implements IRowStrategyFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategyFactory
    /* renamed from: a */
    public IRowStrategy mo28396a(int i) {
        if (i == 2) {
            return new LTRRowFillStrategy();
        }
        switch (i) {
            case 4:
                return new LTRRowFillSpaceStrategy();
            case 5:
                return new LTRRowFillSpaceCenterStrategy();
            case 6:
                return new LTRRowFillSpaceCenterDenseStrategy();
            default:
                return new EmptyRowStrategy();
        }
    }
}
