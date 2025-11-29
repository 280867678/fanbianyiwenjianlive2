package com.blmvl.blvl.adapter;

import com.comod.baselib.list.BaseListViewAdapter;
import p067e.p103c.p104a.p107e.UploadManageVHDelegate;
import p067e.p103c.p104a.p112j.UploadManager;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* loaded from: classes.dex */
public class UploadManageAdapter extends BaseListViewAdapter {

    /* renamed from: a */
    public UploadManager f1025a;

    public UploadManageAdapter(UploadManager bVar) {
        this.f1025a = bVar;
    }

    @Override // com.comod.baselib.list.BaseListViewAdapter
    public VHDelegateImpl createVHDelegate(int i) {
        return new UploadManageVHDelegate(this.f1025a, this);
    }
}
