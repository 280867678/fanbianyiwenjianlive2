package com.wasai.apk.p435im;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.p168a.p169a.JSON;
import com.tencent.qcloud.tim.uikit.base.BaseFragment;
import com.tencent.qcloud.tim.uikit.component.AudioPlayer;
import com.tencent.qcloud.tim.uikit.modules.chat.ChatLayout;
import com.tencent.qcloud.tim.uikit.modules.chat.base.ChatInfo;
import com.tencent.qcloud.tim.uikit.modules.chat.interfaces.ISend;
import com.tencent.qcloud.tim.uikit.modules.chat.interfaces.OnSend;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfoUtil;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorInfoBean;
import com.wasai.apk.bean.ChargeBean;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.GiftBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.bean.UserCenterBean;
import com.wasai.apk.dialog.GiftDialog;
import com.wasai.apk.dialog.ProtectDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.AudioVideoRequester;
import com.wasai.apk.p432g.FocusRequester;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* renamed from: com.wasai.apk.im.ChatFragment */
/* loaded from: classes2.dex */
public class ChatFragment extends BaseFragment {

    /* renamed from: a */
    private View f23001a;

    /* renamed from: b */
    private ChatLayout f23002b;

    /* renamed from: c */
    private ChatInfo f23003c;

    /* renamed from: d */
    private boolean f23004d;

    /* renamed from: e */
    private UserCenterBean f23005e;

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f23001a = layoutInflater.inflate(R.layout.chat_fragment, viewGroup, false);
        return this.f23001a;
    }

    /* renamed from: a */
    private void m3974a() {
        this.f23002b = (ChatLayout) this.f23001a.findViewById(R.id.chat_layout);
        this.f23002b.initDefault();
        this.f23002b.setChatInfo(this.f23003c);
        this.f23002b.getTitleBar().setOnLeftClickListener(new View.OnClickListener() { // from class: com.wasai.apk.im.ChatFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ChatFragment.this.getActivity().finish();
            }
        });
        this.f23002b.getMessageLayout().setOnItemClickListener(new MessageLayout.OnItemClickListener() { // from class: com.wasai.apk.im.ChatFragment.3
            @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.OnItemClickListener
            public void onMessageLongClick(View view, int i, MessageInfo messageInfo) {
                ChatFragment.this.f23002b.getMessageLayout().showItemPopMenu(i - 1, messageInfo, view);
            }

            @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.OnItemClickListener
            public void onUserIconClick(View view, int i, MessageInfo messageInfo) {
                if (messageInfo != null && !messageInfo.isSelf()) {
                    if (ChatFragment.this.f23005e == null) {
                        ChatFragment.this.m3966c();
                    } else {
                        ActorUserInfoActivity.start(ChatFragment.this.getActivity(), ChatFragment.this.m3962e());
                    }
                }
            }
        });
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f23003c = (ChatInfo) getActivity().getIntent().getSerializableExtra("chatInfo");
        this.f23004d = getActivity().getIntent().getBooleanExtra("isKefu", false);
        if (this.f23003c != null) {
            m3974a();
            new ChatLayoutHelper(getActivity()).m3949a(this.f23002b);
            m3969b();
            this.f23002b.setKefu(this.f23004d);
            if (AppManager.f22022c) {
                this.f23002b.openKefu(AppManager.f22022c);
            }
        }
    }

    /* renamed from: b */
    private void m3969b() {
        if (getView() != null) {
            m3966c();
            getView().findViewById(R.id.btn_picture).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.im.ChatFragment.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ImageHelper.m4402b(ChatFragment.this.getActivity(), 2);
                }
            });
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.wasai.apk.im.ChatFragment.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ChatFragment.this.f23005e != null) {
                        if (!ChatFragment.this.f23004d) {
                            if (ChatFragment.this.f23005e.t_sex == ChatFragment.this.m3958g()) {
                                ToastUtil.m3822a(ChatFragment.this.getActivity(), (int) R.string.sex_can_not_communicate);
                                return;
                            } else if (ChatFragment.this.f23005e.t_role == 0 && ChatFragment.this.m3956h() == 0) {
                                ToastUtil.m3822a(ChatFragment.this.getActivity(), (int) R.string.can_not_communicate);
                                return;
                            }
                        }
                        Activity activity = ChatFragment.this.getActivity();
                        boolean z = true;
                        if (ChatFragment.this.f23005e.t_role != 1) {
                            z = false;
                        }
                        AudioVideoRequester bVar = new AudioVideoRequester(activity, z, ChatFragment.this.m3962e(), ChatFragment.this.f23005e.nickName, ChatFragment.this.f23005e.handImg);
                        if (view.getTag() == null) {
                            bVar.m4060a();
                        } else if (ImCustomMessage.Call_Type_Video.equals(view.getTag().toString())) {
                            bVar.m4052b();
                        } else {
                            bVar.m4050c();
                        }
                    } else {
                        ChatFragment.this.m3966c();
                    }
                }
            };
            getView().findViewById(R.id.btn_video).setTag(ImCustomMessage.Call_Type_Video);
            getView().findViewById(R.id.btn_video).setOnClickListener(onClickListener);
            View findViewById = getView().findViewById(R.id.im_protect);
            if (AppManager.m4489h().m4491f().isSexMan()) {
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.im.ChatFragment.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        new ProtectDialog(ChatFragment.this.getActivity(), ChatFragment.this.m3962e()).show();
                    }
                });
            } else {
                findViewById.setVisibility(8);
            }
            getView().findViewById(R.id.btn_gift).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.im.ChatFragment.7
                /* JADX WARN: Type inference failed for: r3v1, types: [com.wasai.apk.im.ChatFragment$7$1] */
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    new GiftDialog(ChatFragment.this.getActivity(), ChatFragment.this.m3962e()) { // from class: com.wasai.apk.im.ChatFragment.7.1
                        @Override // com.wasai.apk.dialog.GiftDialog
                        /* renamed from: a */
                        public void mo3952a(GiftBean giftBean, int i) {
                            ImCustomMessage imCustomMessage = new ImCustomMessage();
                            if (giftBean == null) {
                                imCustomMessage.type = "0";
                                imCustomMessage.gold_number = i;
                                imCustomMessage.gift_name = ChatFragment.this.getResources().getString(R.string.gold);
                            } else {
                                imCustomMessage.type = "1";
                                imCustomMessage.gift_id = giftBean.t_gift_id;
                                imCustomMessage.gift_name = giftBean.t_gift_name;
                                imCustomMessage.gift_still_url = giftBean.t_gift_still_url;
                                imCustomMessage.gift_gif_url = giftBean.t_gift_gif_url;
                                imCustomMessage.gold_number = giftBean.t_gift_gold;
                            }
                            ChatFragment.this.f23002b.getChatManager().sendMessage(MessageInfoUtil.buildCustomMessage(imCustomMessage, JSON.m17447a(imCustomMessage)), false, null);
                        }
                    }.show();
                }
            });
            this.f23002b.setCanSend(new ISend() { // from class: com.wasai.apk.im.ChatFragment.8
                @Override // com.tencent.qcloud.tim.uikit.modules.chat.interfaces.ISend
                public void send(final OnSend onSend) {
                    if (ChatFragment.this.f23005e == null) {
                        ChatFragment.this.m3966c();
                        return;
                    }
                    if (!ChatFragment.this.f23004d) {
                        if (ChatFragment.this.f23005e.t_sex == ChatFragment.this.m3958g()) {
                            ToastUtil.m3822a(ChatFragment.this.getActivity(), (int) R.string.sex_can_not_communicate);
                            return;
                        } else if (ChatFragment.this.f23005e.t_role == 0 && ChatFragment.this.m3956h() == 0) {
                            ToastUtil.m3822a(ChatFragment.this.getActivity(), (int) R.string.can_not_communicate);
                            return;
                        }
                    }
                    HashMap hashMap = new HashMap();
                    hashMap.put("userId", Integer.valueOf(ChatFragment.this.m3960f()));
                    hashMap.put("coverConsumeUserId", Integer.valueOf(ChatFragment.this.m3962e()));
                    OkHttpUtils.m387e().m380a(ChatApi.f21806ab).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.im.ChatFragment.8.1
                        /* renamed from: a */
                        public void onResponse(BaseResponse baseResponse, int i) {
                            if (baseResponse == null) {
                                ToastUtil.m3822a(ChatFragment.this.getActivity(), (int) R.string.system_error);
                            } else if (baseResponse.m_istatus == 1 || baseResponse.m_istatus == 2) {
                                onSend.canSend(true);
                            } else if (baseResponse.m_istatus == -1) {
                                ChargeHelper.m4438a(ChatFragment.this.getActivity());
                            } else if (baseResponse.m_istatus == 3) {
                                ToastUtil.m3821a(ChatFragment.this.getActivity(), baseResponse.m_strMessage);
                                onSend.canSend(true);
                            } else {
                                ToastUtil.m3821a(ChatFragment.this.getActivity(), baseResponse.m_strMessage);
                            }
                        }

                        @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                        public void onError(Call eVar, Exception exc, int i) {
                            super.onError(eVar, exc, i);
                            ToastUtil.m3822a(ChatFragment.this.getActivity(), (int) R.string.system_error);
                        }
                    });
                }
            });
            m3964d();
        }
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 2 && i2 == -1) {
            List<Uri> obtainResult = Matisse.obtainResult(intent);
            if (obtainResult.get(0).toString().contains("com.wasai.apk.fileProvider")) {
                obtainResult.set(0, Uri.fromFile(new File(C6043h.m3863b(getActivity(), obtainResult.get(0)))));
            }
            if (obtainResult.size() > 0) {
                this.f23002b.sendMessage(MessageInfoUtil.buildImageMessage(obtainResult.get(0), true), false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3966c() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(m3962e()));
        OkHttpUtils.m387e().m380a(ChatApi.f21943h).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<UserCenterBean>>() { // from class: com.wasai.apk.im.ChatFragment.9
            /* renamed from: a */
            public void onResponse(BaseResponse<UserCenterBean> baseResponse, int i) {
                UserCenterBean userCenterBean;
                if (baseResponse != null) {
                    boolean z = true;
                    if (baseResponse.m_istatus == 1 && (userCenterBean = baseResponse.m_object) != null) {
                        ChatFragment.this.f23005e = userCenterBean;
                        if (ChatFragment.this.f23005e.isKefu != -1) {
                            ChatFragment chatFragment = ChatFragment.this;
                            if (chatFragment.f23005e.isKefu != 0) {
                                z = false;
                            }
                            chatFragment.f23004d = z;
                            ChatFragment.this.f23002b.setKefu(ChatFragment.this.f23004d);
                        }
                    }
                }
            }
        });
    }

    /* renamed from: d */
    private void m3964d() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(m3960f()));
        hashMap.put("coverUserId", Integer.valueOf(m3962e()));
        OkHttpUtils.m387e().m380a(ChatApi.f21951p).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>>>() { // from class: com.wasai.apk.im.ChatFragment.10
            /* renamed from: a */
            public void onResponse(BaseResponse<ActorInfoBean<CoverUrlBean, LabelBean, ChargeBean, InfoRoomBean>> baseResponse, int i) {
                if (ChatFragment.this.getActivity() != null && !ChatFragment.this.getActivity().isFinishing() && baseResponse != null) {
                    boolean z = true;
                    if (baseResponse.m_istatus == 1 && baseResponse.m_object != null) {
                        ChatFragment chatFragment = ChatFragment.this;
                        if (baseResponse.m_object.isFollow != 1) {
                            z = false;
                        }
                        chatFragment.m3970a(z);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3970a(boolean z) {
        this.f23002b.getTitleBar().getRightIcon().setSelected(z);
        this.f23002b.getTitleBar().setRightIcon(z ? R.drawable.icon_like2 : R.drawable.icon_like);
        this.f23002b.getTitleBar().getRightIcon().setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.im.ChatFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                final boolean z2 = !view.isSelected();
                new FocusRequester() { // from class: com.wasai.apk.im.ChatFragment.2.1
                    @Override // com.wasai.apk.p432g.FocusRequester
                    /* renamed from: a */
                    public void mo3953a(BaseResponse baseResponse, boolean z3) {
                        if (ChatFragment.this.getActivity() != null && !ChatFragment.this.getActivity().isFinishing()) {
                            ChatFragment.this.m3970a(z2);
                        }
                    }
                }.m4032a(ChatFragment.this.m3962e(), z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public int m3962e() {
        return Integer.parseInt(this.f23003c.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public int m3960f() {
        return AppManager.m4489h().m4491f().t_id;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public int m3958g() {
        return AppManager.m4489h().m4491f().t_sex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public int m3956h() {
        return AppManager.m4489h().m4491f().t_role;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        AudioPlayer.getInstance().stopPlay();
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ChatLayout chatLayout = this.f23002b;
        if (chatLayout != null) {
            chatLayout.exitChat();
        }
    }
}
