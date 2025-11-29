package com.blmvl.blvl.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.CreateVideoCollectActivity;
import com.blmvl.blvl.activity.VideoCollectDetailEditActivity;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.blmvl.blvl.event.CreateVideoCollectSuccessEvent;
import com.blmvl.blvl.fragment.VideoCollectListManageFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p107e.VideoCollectManageListVHDelegate;
import p067e.p103c.p104a.p108f.VideoCollectManageActionDialog;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class VideoCollectListManageFragment extends AbsLazyListFragment<VideoCollectInfoBean> {

    /* renamed from: o */
    public LinearLayout f1361o;

    public static VideoCollectListManageFragment newInstance() {
        VideoCollectListManageFragment videoCollectListManageFragment = new VideoCollectListManageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_load_method", 1);
        videoCollectListManageFragment.setArguments(bundle);
        return videoCollectListManageFragment;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: I */
    public String mo20298I() {
        return "get_video_collect_list";
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: a */
    public List<VideoCollectInfoBean> mo20295a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str)) {
                return arrayList;
            }
            JSONObject parseObject = JSON.parseObject(str);
            return parseObject.containsKey(LitePalParser.NODE_LIST) ? JSON.parseArray(parseObject.getString(LitePalParser.NODE_LIST), VideoCollectInfoBean.class) : arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: b */
    public VHDelegateImpl<VideoCollectInfoBean> mo20294b(int i) {
        return new VideoCollectManageListVHDelegate(new VideoCollectManageListVHDelegate.AbstractC4086a() { // from class: e.c.a.g.z
            @Override // p067e.p103c.p104a.p107e.VideoCollectManageListVHDelegate.AbstractC4086a
            /* renamed from: a */
            public final void mo9801a(View view, VideoCollectInfoBean videoCollectInfoBean, int i2) {
                VideoCollectListManageFragment.this.m20297a(view, videoCollectInfoBean, i2);
            }
        });
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: c */
    public void mo20292c(View view) {
        super.mo20292c(view);
        m20291d(view);
        EventBus.m309d().m310c(this);
    }

    /* renamed from: d */
    public final void m20291d(View view) {
        this.f1361o = (LinearLayout) view.findViewById(R.id.btn_create_video_collect);
        this.f1361o.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                VideoCollectListManageFragment.this.m20290e(view2);
            }
        });
        this.f1121k.setOnItemClickListener(new BaseListViewAdapter.AbstractC0888a() { // from class: e.c.a.g.y
            @Override // com.comod.baselib.list.BaseListViewAdapter.AbstractC0888a
            /* renamed from: a */
            public final void mo9802a(View view2, Object obj, int i) {
                VideoCollectListManageFragment.this.m20293b(view2, (VideoCollectInfoBean) obj, i);
            }
        });
    }

    /* renamed from: e */
    public /* synthetic */ void m20290e(View view) {
        CreateVideoCollectActivity.m21209a(getContext());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onCreateVideoCollectSuccessEvent(CreateVideoCollectSuccessEvent createVideoCollectSuccessEvent) {
        try {
            m20522W();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.m309d().m308d(this);
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment, com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_video_collect_manage;
    }

    @Override // com.blmvl.blvl.fragment.AbsLazyListFragment
    /* renamed from: w */
    public String mo20289w() {
        return "/api/usertopic/listOfTopic";
    }

    /* renamed from: b */
    public /* synthetic */ void m20293b(View view, VideoCollectInfoBean videoCollectInfoBean, int i) {
        if (videoCollectInfoBean != null) {
            try {
                VideoCollectDetailEditActivity.m20746a(getContext(), videoCollectInfoBean.getId());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m20297a(View view, VideoCollectInfoBean videoCollectInfoBean, int i) {
        VideoCollectManageActionDialog p0Var = new VideoCollectManageActionDialog(getContext(), videoCollectInfoBean);
        p0Var.m9875a(new VideoCollectManageActionDialog.AbstractC4155c() { // from class: e.c.a.g.a0
            @Override // p067e.p103c.p104a.p108f.VideoCollectManageActionDialog.AbstractC4155c
            /* renamed from: a */
            public final void mo9806a(VideoCollectInfoBean videoCollectInfoBean2) {
                VideoCollectListManageFragment.this.m20296a(videoCollectInfoBean2);
            }
        });
        DialogUtil.m9457a(getContext(), p0Var);
    }

    /* renamed from: a */
    public /* synthetic */ void m20296a(VideoCollectInfoBean videoCollectInfoBean) {
        try {
            m20522W();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
