package com.beloo.widget.chipslayoutmanager.p116a;

/* renamed from: com.beloo.widget.chipslayoutmanager.a.j */
/* loaded from: classes.dex */
public class ColumnStrategyFactory implements IRowStrategyFactory {
    @Override // com.beloo.widget.chipslayoutmanager.p116a.IRowStrategyFactory
    /* renamed from: a */
    public IRowStrategy mo28396a(int i) {
        if (i == 2) {
            return new ColumnFillStrategy();
        }
        switch (i) {
            case 4:
                return new ColumnFillSpaceStrategy();
            case 5:
                return new ColumnFillSpaceCenterStrategy();
            case 6:
                return new ColumnFillSpaceCenterDenseStrategy();
            default:
                return new EmptyRowStrategy();
        }
    }
}
