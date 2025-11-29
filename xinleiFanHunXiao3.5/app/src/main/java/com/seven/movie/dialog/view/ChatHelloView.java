package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p071im.bean.ChatInfo;
import com.seven.movie.commonservice.p071im.service.IMModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.C4417R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020\u001fH\u0014J\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020\u001fH\u0002J&\u0010%\u001a\u00020\u001f2\b\u0010&\u001a\u0004\u0018\u00010\u00152\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010*\u001a\u00020\u001fH\u0002J\b\u0010+\u001a\u00020\u001fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m104d2 = {"Lcom/seven/movie/dialog/view/ChatHelloView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "actorOneAvatar", "Lde/hdodenhof/circleimageview/CircleImageView;", "actorOneContainer", "Landroid/widget/LinearLayout;", "actorOneName", "Landroid/widget/TextView;", "actorSay", "Lcom/flyco/roundview/RoundTextView;", "actorThreeAvatar", "actorThreeContainer", "actorThreeName", "actorTwoAvatar", "actorTwoContainer", "actorTwoName", "helloChatInfoList", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "getHelloChatInfoList", "()Ljava/util/List;", "setHelloChatInfoList", "(Ljava/util/List;)V", "mHImageConfig", "Lcom/seven/movie/commonres/image/HImageConfig;", "mIMModelService", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "drawActorView", "", "getImplLayoutId", "", "init", "sayHello", "showOneActor", "showSingleActor", "chatInfo", "actorAvatar", "Landroid/widget/ImageView;", "actorName", "showThreeActor", "showTwoActor", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class ChatHelloView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private CircleImageView actorOneAvatar;
    private LinearLayout actorOneContainer;
    private TextView actorOneName;
    private RoundTextView actorSay;
    private CircleImageView actorThreeAvatar;
    private LinearLayout actorThreeContainer;
    private TextView actorThreeName;
    private CircleImageView actorTwoAvatar;
    private LinearLayout actorTwoContainer;
    private TextView actorTwoName;
    @Nullable
    private List<ChatInfo> helloChatInfoList;
    private HImageConfig mHImageConfig;
    private IMModelService mIMModelService;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatHelloView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final List<ChatInfo> getHelloChatInfoList() {
        return this.helloChatInfoList;
    }

    public final void setHelloChatInfoList(@Nullable List<ChatInfo> list) {
        this.helloChatInfoList = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_chat_hello;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.actorOneContainer = (LinearLayout) findViewById(C4417R.C4422id.ll_chat_hello_actor_one_container);
        this.actorOneAvatar = (CircleImageView) findViewById(C4417R.C4422id.civ_chat_hello_actor_one_avatar);
        this.actorOneName = (TextView) findViewById(C4417R.C4422id.tv_chat_hello_actor_one_name);
        this.actorTwoContainer = (LinearLayout) findViewById(C4417R.C4422id.ll_chat_hello_actor_two_container);
        this.actorTwoAvatar = (CircleImageView) findViewById(C4417R.C4422id.civ_chat_hello_actor_two_avatar);
        this.actorTwoName = (TextView) findViewById(C4417R.C4422id.tv_chat_hello_actor_two_name);
        this.actorThreeContainer = (LinearLayout) findViewById(C4417R.C4422id.ll_chat_hello_actor_three_container);
        this.actorThreeAvatar = (CircleImageView) findViewById(C4417R.C4422id.civ_chat_hello_actor_three_avatar);
        this.actorThreeName = (TextView) findViewById(C4417R.C4422id.tv_chat_hello_actor_three_name);
        this.actorSay = (RoundTextView) findViewById(C4417R.C4422id.rtv_chat_hello_say);
        RoundTextView roundTextView = this.actorSay;
        if (roundTextView != null) {
            roundTextView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.ChatHelloView$init$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    ChatHelloView.this.sayHello();
                }
            });
        }
        this.mHImageConfig = new HImageConfig(getContext());
        this.mIMModelService = (IMModelService) ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.CHAT_MODEL_SERVICE);
        drawActorView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sayHello() {
        ArrayList arrayList = new ArrayList();
        List<ChatInfo> list = this.helloChatInfoList;
        if (list != null) {
            for (ChatInfo chatInfo : list) {
                arrayList.add(Integer.valueOf((chatInfo != null ? Integer.valueOf(chatInfo.getOtherUid()) : null).intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            dismiss();
            return;
        }
        IMModelService iMModelService = this.mIMModelService;
        if (iMModelService != null) {
            iMModelService.sayHello(arrayList, new NetModelCallback<Object>() { // from class: com.seven.movie.dialog.view.ChatHelloView$sayHello$2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onSuccess(@Nullable Object obj) {
                    ChatHelloView.this.dismiss();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                    ChatHelloView.this.dismiss();
                }
            });
        }
    }

    private final void drawActorView() {
        List<ChatInfo> list = this.helloChatInfoList;
        int i = 0;
        if (!(list == null || list.isEmpty())) {
            List<ChatInfo> list2 = this.helloChatInfoList;
            if (list2 != null) {
                i = list2.size();
            }
            if (i == 1) {
                showOneActor();
            } else if (i != 2) {
                showThreeActor();
            } else {
                showTwoActor();
            }
        }
    }

    private final void showOneActor() {
        LinearLayout linearLayout = this.actorOneContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.actorTwoContainer;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        LinearLayout linearLayout3 = this.actorThreeContainer;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        List<ChatInfo> list = this.helloChatInfoList;
        if ((list != null ? list.size() : 0) >= 1) {
            List<ChatInfo> list2 = this.helloChatInfoList;
            showSingleActor(list2 != null ? list2.get(0) : null, this.actorTwoAvatar, this.actorTwoName);
        }
    }

    private final void showTwoActor() {
        LinearLayout linearLayout = this.actorOneContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.actorTwoContainer;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        LinearLayout linearLayout3 = this.actorThreeContainer;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        LinearLayout linearLayout4 = this.actorOneContainer;
        ChatInfo chatInfo = null;
        ViewGroup.LayoutParams layoutParams = linearLayout4 != null ? linearLayout4.getLayoutParams() : null;
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = ArmsUtils.dip2px(getContext(), 40.0f);
            }
            LinearLayout linearLayout5 = this.actorOneContainer;
            if (linearLayout5 != null) {
                linearLayout5.setLayoutParams(layoutParams2);
            }
            LinearLayout linearLayout6 = this.actorThreeContainer;
            ViewGroup.LayoutParams layoutParams3 = linearLayout6 != null ? linearLayout6.getLayoutParams() : null;
            if (layoutParams3 != null) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                if (layoutParams4 != null) {
                    layoutParams4.rightMargin = ArmsUtils.dip2px(getContext(), 40.0f);
                }
                LinearLayout linearLayout7 = this.actorThreeContainer;
                if (linearLayout7 != null) {
                    linearLayout7.setLayoutParams(layoutParams4);
                }
                List<ChatInfo> list = this.helloChatInfoList;
                if ((list != null ? list.size() : 0) >= 2) {
                    List<ChatInfo> list2 = this.helloChatInfoList;
                    showSingleActor(list2 != null ? list2.get(0) : null, this.actorOneAvatar, this.actorOneName);
                    List<ChatInfo> list3 = this.helloChatInfoList;
                    if (list3 != null) {
                        chatInfo = list3.get(1);
                    }
                    showSingleActor(chatInfo, this.actorThreeAvatar, this.actorThreeName);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    private final void showThreeActor() {
        LinearLayout linearLayout = this.actorOneContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.actorTwoContainer;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        LinearLayout linearLayout3 = this.actorThreeContainer;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        List<ChatInfo> list = this.helloChatInfoList;
        if ((list != null ? list.size() : 0) >= 3) {
            List<ChatInfo> list2 = this.helloChatInfoList;
            ChatInfo chatInfo = null;
            showSingleActor(list2 != null ? list2.get(0) : null, this.actorOneAvatar, this.actorOneName);
            List<ChatInfo> list3 = this.helloChatInfoList;
            showSingleActor(list3 != null ? list3.get(1) : null, this.actorTwoAvatar, this.actorTwoName);
            List<ChatInfo> list4 = this.helloChatInfoList;
            if (list4 != null) {
                chatInfo = list4.get(2);
            }
            showSingleActor(chatInfo, this.actorThreeAvatar, this.actorThreeName);
        }
    }

    private final void showSingleActor(ChatInfo chatInfo, ImageView imageView, TextView textView) {
        String str;
        String str2;
        if (chatInfo == null || (str = chatInfo.getAvatarUrl()) == null) {
            str = "";
        }
        if (chatInfo == null || (str2 = chatInfo.getNickName()) == null) {
            str2 = "";
        }
        HImageConfig hImageConfig = this.mHImageConfig;
        if (hImageConfig != null) {
            Intrinsics.checkNotNull(imageView);
            hImageConfig.loadImg(imageView, str, C4417R.mipmap.air_img_avatar, true);
        }
        if (textView != null) {
            textView.setText(str2);
        }
    }
}
