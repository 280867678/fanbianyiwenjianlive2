package com.niming.weipa.p298ui.record_video.activity;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.record_video.activity.ChooseTopicActivity_ViewBinding */
/* loaded from: classes2.dex */
public class ChooseTopicActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private ChooseTopicActivity f31842b;

    @UiThread
    public ChooseTopicActivity_ViewBinding(ChooseTopicActivity chooseTopicActivity) {
        this(chooseTopicActivity, chooseTopicActivity.getWindow().getDecorView());
    }

    @UiThread
    public ChooseTopicActivity_ViewBinding(ChooseTopicActivity chooseTopicActivity, View view) {
        this.f31842b = chooseTopicActivity;
        chooseTopicActivity.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recyclerView2, "field 'recyclerView'", RecyclerView.class);
        chooseTopicActivity.title = (TitleView) Utils.m34300b(view, R.id.titleView2, "field 'title'", TitleView.class);
        chooseTopicActivity.tvSelectedNum = (TextView) Utils.m34300b(view, R.id.tvSelectedNum, "field 'tvSelectedNum'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ChooseTopicActivity chooseTopicActivity = this.f31842b;
        if (chooseTopicActivity != null) {
            this.f31842b = null;
            chooseTopicActivity.recyclerView = null;
            chooseTopicActivity.title = null;
            chooseTopicActivity.tvSelectedNum = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
