package com.arialyy.aria.http;

import com.arialyy.aria.core.common.AbsNormalEntity;
import com.arialyy.aria.core.common.SubThreadConfig;
import com.arialyy.aria.core.task.AbsThreadTaskAdapter;

/* loaded from: classes.dex */
public abstract class BaseHttpThreadTaskAdapter extends AbsThreadTaskAdapter {
    protected HttpTaskOption mTaskOption = (HttpTaskOption) getTaskWrapper().getTaskOption();

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseHttpThreadTaskAdapter(SubThreadConfig subThreadConfig) {
        super(subThreadConfig);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: getEntity */
    public AbsNormalEntity mo26605getEntity() {
        return (AbsNormalEntity) getTaskWrapper().mo26604getEntity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getFileName() {
        return mo26605getEntity().getFileName();
    }
}
