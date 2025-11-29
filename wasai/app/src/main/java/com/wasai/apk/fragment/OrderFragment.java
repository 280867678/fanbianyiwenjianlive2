package com.wasai.apk.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.wasai.apk.R;
import com.wasai.apk.activity.AutoAudioChatActivity;
import com.wasai.apk.activity.VideoChatAutoActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorCoverBean;
import com.wasai.apk.dialog.VipDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideRoundTransform;
import com.wasai.apk.p429d.AutoCallManager;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class OrderFragment extends BaseFragment implements AutoCallManager.AbstractC5597a {
    private ActorCoverBean actorCoverBean;
    @BindView
    View actorTv;
    @BindView
    RadioButton audioRb;
    @BindView
    TextView callTv;
    @SuppressLint({"HandlerLeak"})
    private Handler handler = new Handler() { // from class: com.wasai.apk.fragment.OrderFragment.3
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (OrderFragment.this.list != null && OrderFragment.this.index <= OrderFragment.this.list.size() - 1) {
                int width = OrderFragment.this.imgIv.getWidth();
                int height = OrderFragment.this.imgIv.getHeight();
                if (width == 0) {
                    width = 720;
                }
                if (height == 0) {
                    height = 1280;
                }
                if (OrderFragment.this.actorCoverBean != null) {
                    Glide.m11477a(OrderFragment.this.getActivity()).m11132a(OrderFragment.this.actorCoverBean.t_cover_img).m11385c(width, height).m11158a((TransitionOptions) DrawableTransitionOptions.m10574a(300)).m11391a(new CenterCrop(), new GlideRoundTransform(5)).m11167a(OrderFragment.this.overImgIv);
                }
                OrderFragment orderFragment = OrderFragment.this;
                orderFragment.actorCoverBean = (ActorCoverBean) orderFragment.list.get(OrderFragment.this.index);
                Glide.m11477a(OrderFragment.this.getActivity()).m11132a(OrderFragment.this.actorCoverBean.t_cover_img).m11385c(width, height).m11158a((TransitionOptions) DrawableTransitionOptions.m10574a(300)).m11391a(new CenterCrop(), new GlideRoundTransform(5)).m11167a(OrderFragment.this.imgIv);
                OrderFragment.this.startLoopCover(1);
            }
        }
    };
    @BindView
    ImageView imgIv;
    private int index;
    boolean isInit;
    private List<ActorCoverBean> list;
    @BindView
    ImageView overImgIv;
    Unbinder unbinder;
    @BindView
    RadioButton videoRb;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_order;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        if (isActor()) {
            this.actorTv.setVisibility(0);
        }
        this.imgIv.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.wasai.apk.fragment.OrderFragment.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                OrderFragment orderFragment = OrderFragment.this;
                orderFragment.isInit = true;
                orderFragment.imgIv.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                OrderFragment.this.setImgs();
            }
        });
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void showChanged(boolean z) {
        if (z) {
            startLoopCover(0);
            setImgs();
            AutoCallManager.m4450e().m4457a(true);
            return;
        }
        AutoCallManager.m4450e().m4457a(false);
        this.handler.removeCallbacksAndMessages(null);
    }

    private final void resetUi() {
        TextView textView = this.callTv;
        if (textView != null) {
            textView.setClickable(true);
            this.callTv.setText(R.string.order_chat_btn);
        }
    }

    private final void startUi() {
        this.callTv.setClickable(false);
        this.callTv.setText(AutoCallManager.m4450e().m4452d());
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.m21582a(this, onCreateView);
        return onCreateView;
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AutoCallManager.m4450e().m4462a(this);
        AutoCallManager.m4450e().m4465a();
        if (isActor()) {
            this.imgIv.setSelected(true);
        }
        this.videoRb.setChecked(AutoCallManager.m4450e().m4454c());
        this.audioRb.setChecked(true ^ AutoCallManager.m4450e().m4454c());
        this.videoRb.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.wasai.apk.fragment.OrderFragment.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    AutoCallManager.m4450e().m4465a();
                } else {
                    AutoCallManager.m4450e().m4456b();
                }
            }
        });
    }

    private boolean isActor() {
        return AppManager.m4489h().m4491f().t_role == 1;
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.unbinder.mo4074a();
        AutoCallManager.m4450e().m4446g();
        AutoCallManager.m4450e().m4462a((AutoCallManager.AbstractC5597a) null);
        this.handler.removeCallbacksAndMessages(null);
        this.handler = null;
    }

    @OnClick
    public void onClick() {
        if (!AppManager.m4489h().m4491f().isVipOrSVip()) {
            new VipDialog(getActivity()).show();
            return;
        }
        boolean z = false;
        if (AutoCallManager.m4450e().m4454c()) {
            if (AppManager.m4489h().m4491f().t_role == 1) {
                z = true;
            }
            VideoChatAutoActivity.start(z);
            return;
        }
        if (AppManager.m4489h().m4491f().t_role != 1) {
            z = true;
        }
        AutoAudioChatActivity.startCall(z);
    }

    @Override // com.wasai.apk.p429d.AutoCallManager.AbstractC5597a
    public void onTime(String str) {
        this.callTv.setText(str);
    }

    @Override // com.wasai.apk.p429d.AutoCallManager.AbstractC5597a
    public void onRunning(boolean z) {
        if (z) {
            startUi();
        } else {
            resetUi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImgs() {
        if (!isActor() && this.isInit) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", this.mContext.getUserId());
            OkHttpUtils.m387e().m380a(ChatApi.f21934cx).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<List<ActorCoverBean>>>() { // from class: com.wasai.apk.fragment.OrderFragment.4
                /* renamed from: a */
                public void onResponse(BaseResponse<List<ActorCoverBean>> baseResponse, int i) {
                    if (OrderFragment.this.isAdded() && baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null && baseResponse.m_object.size() > 0) {
                        OrderFragment.this.list = baseResponse.m_object;
                        OrderFragment.this.index = 0;
                        OrderFragment.this.handler.removeCallbacksAndMessages(null);
                        OrderFragment.this.handler.sendEmptyMessage(0);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLoopCover(int i) {
        List<ActorCoverBean> list;
        if (this.list != null) {
            this.index += i;
            if (this.index > list.size() - 1) {
                this.index = 0;
            }
            this.handler.removeCallbacksAndMessages(null);
            this.handler.sendEmptyMessageDelayed(0, 3000L);
        }
    }
}
