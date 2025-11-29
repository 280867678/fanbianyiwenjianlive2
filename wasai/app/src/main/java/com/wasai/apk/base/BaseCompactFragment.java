package com.wasai.apk.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.wasai.apk.bean.ChatUserInfo;
import com.wasai.apk.p429d.SharedPreferenceHelper;

/* loaded from: classes2.dex */
public abstract class BaseCompactFragment extends LazyFragment {
    public Activity mContext;

    protected abstract int initLayout();

    protected abstract void initView(View view, Bundle bundle);

    protected abstract void onFirstVisible();

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mContext = getActivity();
        View inflate = LayoutInflater.from(getContext()).inflate(initLayout(), viewGroup, false);
        initView(inflate, bundle);
        this.mIsViewPrepared = true;
        return inflate;
    }

    @Override // com.wasai.apk.base.LazyFragment
    protected void onFirstVisibleToUser() {
        onFirstVisible();
        this.mIsDataLoadCompleted = true;
    }

    public String getUserId() {
        if (AppManager.m4489h() == null) {
            return "";
        }
        ChatUserInfo f = AppManager.m4489h().m4491f();
        if (f == null) {
            return String.valueOf(SharedPreferenceHelper.m4355a(this.mContext.getApplicationContext()).t_id);
        }
        int i = f.t_id;
        if (i >= 0) {
            return String.valueOf(i);
        }
        return "";
    }
}
