package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.CreateCourseItemVHDelegate;
import p067e.p103c.p104a.p107e.CreateCourseSmallItemVHDelegate;
import p067e.p103c.p104a.p107e.CreateCourseTitleVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class CreateCourseAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 2) {
            return new CreateCourseSmallItemVHDelegate();
        }
        if (i == 3) {
            return new CreateCourseItemVHDelegate();
        }
        return new CreateCourseTitleVHDelegate();
    }
}
