package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.HotCollectVHDelegate;
import p067e.p103c.p104a.p107e.MainFeaturedVideoBodyVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBannerVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodyDiscoverItemVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodySetItemVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodyTagItemVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodyTitleVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoBodyVHDelegate;
import p067e.p103c.p104a.p107e.MainVideoFunVHDelegate;
import p067e.p103c.p104a.p107e.VideoTopRankVHDelegate;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class MainVideoAdapter extends BaseListViewAdapter {
    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        if (i == 2) {
            return new MainVideoFunVHDelegate();
        }
        if (i == 1) {
            return new MainVideoBannerVHDelegate();
        }
        if (i == 4) {
            return new VideoTopRankVHDelegate();
        }
        if (i == 5) {
            return new MainVideoBodyTitleVHDelegate();
        }
        if (i == 6 || i == 10 || i == 11) {
            return new MainFeaturedVideoBodyVHDelegate();
        }
        if (i == 7) {
            return new MainVideoBodyTagItemVHDelegate();
        }
        if (i == 8) {
            return new MainVideoBodySetItemVHDelegate();
        }
        if (i == 9) {
            return new MainVideoBodyDiscoverItemVHDelegate();
        }
        if (i == 12) {
            return new HotCollectVHDelegate();
        }
        return new MainVideoBodyVHDelegate();
    }
}
