package com.one.cucumber.adapter;

import android.content.Context;
import android.os.Message;
import android.support.p019v4.app.FragmentManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.gson.reflect.TypeToken;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UserInfoBean;
import com.one.cucumber.entity.VideoDetail;
import com.one.cucumber.net.CucumberCallback;
import com.one.cucumber.net.CucumberParams;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.p292ui.comment.VideoCommentDetailDialogFragment;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.recyclerview.BaseRecyclerViewAdapter;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SmallVideoSearchTagAdapter extends BaseRecyclerViewAdapter<Object> implements ResponseObserver {

    /* renamed from: a */
    public static final int f28388a = 226;

    /* renamed from: h */
    private static UserInfoBean f28389h = null;

    /* renamed from: j */
    private static long f28390j = 0;

    /* renamed from: k */
    private static final long f28391k = 1000;

    /* renamed from: b */
    private VideoCommentDetailDialogFragment f28392b;

    /* renamed from: c */
    private FragmentManager f28393c;

    /* renamed from: d */
    private int f28394d;

    /* renamed from: g */
    private RecyclerView f28395g;

    /* renamed from: i */
    private int f28396i;

    /* renamed from: l */
    private boolean f28397l;

    /* renamed from: m */
    private int f28398m;

    /* renamed from: n */
    private AbstractC10556h f28399n;

    /* renamed from: o */
    private AbstractC10556h f28400o;

    /* renamed from: p */
    private AbstractC10556h f28401p;

    /* renamed from: q */
    private VideoDetail f28402q;

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo35595b(int i) {
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleRequestCancel(Message message) {
        return false;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        return false;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        return false;
    }

    public SmallVideoSearchTagAdapter(Context context, int i, FragmentManager fragmentManager, int i2, RecyclerView recyclerView, UserInfoBean userInfoBean, AbstractC10556h hVar, AbstractC10556h hVar2, AbstractC10556h hVar3) {
        super(context, i);
        this.f28393c = fragmentManager;
        this.f28394d = i2;
        this.f28395g = recyclerView;
        f28389h = userInfoBean;
        this.f28399n = hVar3;
        this.f28400o = hVar2;
        this.f28401p = hVar;
    }

    /* renamed from: a */
    public void m41726a(VideoDetail videoDetail) {
        this.f28402q = videoDetail;
        VideoCommentDetailDialogFragment videoCommentDetailDialogFragment = this.f28392b;
        if (videoCommentDetailDialogFragment != null) {
            videoCommentDetailDialogFragment.m40062b(this.f28402q);
        }
    }

    public SmallVideoSearchTagAdapter(Context context, int i) {
        super(context, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter, com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder, Object obj) {
        super.convert(baseViewHolder, obj);
        ((TextView) baseViewHolder.getView(C8607R.C8610id.tv_tag)).setText(obj.toString());
    }

    @Override // com.one.cucumber.recyclerview.BaseRecyclerViewAdapter
    /* renamed from: b */
    public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        super.mo38185b(baseQuickAdapter, view, i);
        if (view.getId() != C8607R.C8610id.guess_pic) {
            int i2 = C8607R.C8610id.mov_name;
        }
    }

    /* renamed from: b */
    private boolean m41725b() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - f28390j <= 1000) {
            return false;
        }
        f28390j = currentTimeMillis;
        return true;
    }

    /* renamed from: a */
    private void m41727a(int i) {
        CucumberParams cucumberParams = new CucumberParams(C8915i.m41417a(1001), C8915i.f29140aI);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", i);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        cucumberParams.setBodyContent(jSONObject.toString());
        cucumberParams.setAsJsonContent(true);
        cucumberParams.post(new CucumberCallback(this, 226, new TypeToken<ArrayList<Object>>() { // from class: com.one.cucumber.adapter.SmallVideoSearchTagAdapter.1
        }.getType()));
    }

    /* renamed from: a */
    public VideoCommentDetailDialogFragment m41728a() {
        VideoCommentDetailDialogFragment videoCommentDetailDialogFragment = this.f28392b;
        if (videoCommentDetailDialogFragment != null) {
            return videoCommentDetailDialogFragment;
        }
        return null;
    }
}
