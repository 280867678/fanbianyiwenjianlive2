package com.one.cucumber.p292ui.video;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.event.GirlMovChangeEvent;
import com.one.cucumber.entity.event.ReleaseShortVideoStateEvent;
import com.one.cucumber.recyclerview.BaseRecyclerViewFragment;
import de.greenrobot.event.EventBus;

/* renamed from: com.one.cucumber.ui.video.TestFragment */
/* loaded from: classes4.dex */
public class TestFragment extends BaseRecyclerViewFragment {

    /* renamed from: b */
    private static AbstractC10556h f35307b;

    /* renamed from: a */
    TextView f35308a;

    /* renamed from: a */
    public static void m37254a(Context context, int i) {
        context.startActivity(new Intent(context, TestFragment.class));
    }

    @Override // com.one.cucumber.base.BaseFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    /* renamed from: a */
    public static TestFragment m37252a(AbstractC10556h hVar) {
        TestFragment testFragment = new TestFragment();
        f35307b = hVar;
        testFragment.setArguments(new Bundle());
        return testFragment;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public int getLayout() {
        return C8607R.C8611layout.fragment_test;
    }

    @Override // com.one.cucumber.base.AbstractC8854b
    public void bindView() {
        this.f35308a = (TextView) findViewById(C8607R.C8610id.tv_jump_dp);
        this.f35308a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.ui.video.TestFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                EventBus.getDefault().post(new ReleaseShortVideoStateEvent(1));
                if (TestFragment.f35307b != null) {
                    TestFragment.f35307b.refreshAction(true);
                }
                Intent intent = new Intent(TestFragment.this.mContext, VideoPlayActivity.class);
                intent.setFlags(131072);
                Bundle bundle = new Bundle();
                bundle.putInt("movid", 141073);
                intent.setClass(TestFragment.this.mContext, VideoPlayActivity.class);
                intent.putExtras(bundle);
                TestFragment.this.startActivity(intent);
                EventBus.getDefault().post(new GirlMovChangeEvent(141073, null));
            }
        });
    }
}
