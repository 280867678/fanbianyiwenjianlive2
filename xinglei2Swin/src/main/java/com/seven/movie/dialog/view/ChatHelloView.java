package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.core.RouterHub.ChatComponent;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.commonservice.im.service.IMModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.R;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020!H\u0014J\b\u0010\"\u001a\u00020\u001fH\u0014J\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020\u001fH\u0002J&\u0010%\u001a\u00020\u001f2\b\u0010&\u001a\u0004\u0018\u00010\u00152\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010*\u001a\u00020\u001fH\u0002J\b\u0010+\u001a\u00020\u001fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/seven/movie/dialog/view/ChatHelloView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "actorOneAvatar", "Lde/hdodenhof/circleimageview/CircleImageView;", "actorOneContainer", "Landroid/widget/LinearLayout;", "actorOneName", "Landroid/widget/TextView;", "actorSay", "Lcom/flyco/roundview/RoundTextView;", "actorThreeAvatar", "actorThreeContainer", "actorThreeName", "actorTwoAvatar", "actorTwoContainer", "actorTwoName", "helloChatInfoList", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "getHelloChatInfoList", "()Ljava/util/List;", "setHelloChatInfoList", "(Ljava/util/List;)V", "mHImageConfig", "Lcom/seven/movie/commonres/image/HImageConfig;", "mIMModelService", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "drawActorView", "", "getImplLayoutId", "", "init", "sayHello", "showOneActor", "showSingleActor", "chatInfo", "actorAvatar", "Landroid/widget/ImageView;", "actorName", "showThreeActor", "showTwoActor", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public ChatHelloView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    @Nullable
    public final List<ChatInfo> getHelloChatInfoList() {
        return this.helloChatInfoList;
    }

    public final void setHelloChatInfoList(@Nullable List<ChatInfo> list) {
        this.helloChatInfoList = list;
    }

    protected int getImplLayoutId() {
        return R.layout.m_chat_hello;
    }

    protected void init() {
        super.init();
        this.actorOneContainer = (LinearLayout) findViewById(R.id.ll_chat_hello_actor_one_container);
        this.actorOneAvatar = (CircleImageView) findViewById(R.id.civ_chat_hello_actor_one_avatar);
        this.actorOneName = (TextView) findViewById(R.id.tv_chat_hello_actor_one_name);
        this.actorTwoContainer = (LinearLayout) findViewById(R.id.ll_chat_hello_actor_two_container);
        this.actorTwoAvatar = (CircleImageView) findViewById(R.id.civ_chat_hello_actor_two_avatar);
        this.actorTwoName = (TextView) findViewById(R.id.tv_chat_hello_actor_two_name);
        this.actorThreeContainer = (LinearLayout) findViewById(R.id.ll_chat_hello_actor_three_container);
        this.actorThreeAvatar = (CircleImageView) findViewById(R.id.civ_chat_hello_actor_three_avatar);
        this.actorThreeName = (TextView) findViewById(R.id.tv_chat_hello_actor_three_name);
        this.actorSay = (RoundTextView) findViewById(R.id.rtv_chat_hello_say);
        TextView textView = this.actorSay;
        if (textView != null) {
            textView.setOnClickListener(new ChatHelloView$init$1(this));
        }
        this.mHImageConfig = new HImageConfig(getContext());
        this.mIMModelService = (IMModelService) ARouterUtils.convertServiceForUri(ChatComponent.CHAT_MODEL_SERVICE);
        drawActorView();
    }

    private final void sayHello() {
        Object arrayList = new ArrayList();
        Iterable<ChatInfo> iterable = this.helloChatInfoList;
        if (iterable != null) {
            for (ChatInfo chatInfo : iterable) {
                arrayList.add(Integer.valueOf((chatInfo != null ? Integer.valueOf(chatInfo.getOtherUid()) : null).intValue()));
            }
        }
        if (arrayList.isEmpty()) {
            dismiss();
            return;
        }
        IMModelService iMModelService = this.mIMModelService;
        if (iMModelService != null) {
            iMModelService.sayHello(arrayList, new ChatHelloView$sayHello$2(this));
        }
    }

    private final void drawActorView() {
        Object obj;
        List list;
        Collection collection = this.helloChatInfoList;
        int i = 0;
        if (collection != null) {
            if (!collection.isEmpty()) {
                obj = null;
                if (obj != null) {
                    list = this.helloChatInfoList;
                    if (list != null) {
                        i = list.size();
                    }
                    if (i != 1) {
                        showOneActor();
                    } else if (i == 2) {
                        showThreeActor();
                    } else {
                        showTwoActor();
                    }
                }
            }
        }
        obj = 1;
        if (obj != null) {
            list = this.helloChatInfoList;
            if (list != null) {
                i = list.size();
            }
            if (i != 1) {
                showOneActor();
            } else if (i == 2) {
                showTwoActor();
            } else {
                showThreeActor();
            }
        }
    }

    private final void showOneActor() {
        LinearLayout linearLayout = this.actorOneContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        linearLayout = this.actorTwoContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        linearLayout = this.actorThreeContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        List list = this.helloChatInfoList;
        if ((list != null ? list.size() : 0) >= 1) {
            list = this.helloChatInfoList;
            showSingleActor(list != null ? (ChatInfo) list.get(0) : null, this.actorTwoAvatar, this.actorTwoName);
        }
    }

    private final void showTwoActor() {
        LinearLayout linearLayout = this.actorOneContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        linearLayout = this.actorTwoContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        linearLayout = this.actorThreeContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        linearLayout = this.actorOneContainer;
        ChatInfo chatInfo = null;
        LayoutParams layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
        String str = "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams";
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = ArmsUtils.dip2px(getContext(), 40.0f);
            }
            LinearLayout linearLayout2 = this.actorOneContainer;
            if (linearLayout2 != null) {
                linearLayout2.setLayoutParams(layoutParams2);
            }
            linearLayout = this.actorThreeContainer;
            layoutParams = linearLayout != null ? linearLayout.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (layoutParams2 != null) {
                    layoutParams2.rightMargin = ArmsUtils.dip2px(getContext(), 40.0f);
                }
                LinearLayout linearLayout3 = this.actorThreeContainer;
                if (linearLayout3 != null) {
                    linearLayout3.setLayoutParams(layoutParams2);
                }
                List list = this.helloChatInfoList;
                if ((list != null ? list.size() : 0) >= 2) {
                    list = this.helloChatInfoList;
                    showSingleActor(list != null ? (ChatInfo) list.get(0) : null, this.actorOneAvatar, this.actorOneName);
                    list = this.helloChatInfoList;
                    if (list != null) {
                        chatInfo = (ChatInfo) list.get(1);
                    }
                    showSingleActor(chatInfo, this.actorThreeAvatar, this.actorThreeName);
                    return;
                }
                return;
            }
            throw new NullPointerException(str);
        }
        throw new NullPointerException(str);
    }

    private final void showThreeActor() {
        LinearLayout linearLayout = this.actorOneContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        linearLayout = this.actorTwoContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        linearLayout = this.actorThreeContainer;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        List list = this.helloChatInfoList;
        if ((list != null ? list.size() : 0) >= 3) {
            list = this.helloChatInfoList;
            ChatInfo chatInfo = null;
            showSingleActor(list != null ? (ChatInfo) list.get(0) : null, this.actorOneAvatar, this.actorOneName);
            list = this.helloChatInfoList;
            showSingleActor(list != null ? (ChatInfo) list.get(1) : null, this.actorTwoAvatar, this.actorTwoName);
            list = this.helloChatInfoList;
            if (list != null) {
                chatInfo = (ChatInfo) list.get(2);
            }
            showSingleActor(chatInfo, this.actorThreeAvatar, this.actorThreeName);
        }
    }

    private final void showSingleActor(ChatInfo chatInfo, ImageView imageView, TextView textView) {
        String avatarUrl;
        HImageConfig hImageConfig;
        String str = "";
        if (chatInfo != null) {
            avatarUrl = chatInfo.getAvatarUrl();
            if (avatarUrl != null) {
                if (chatInfo != null) {
                    chatInfo = chatInfo.getNickName();
                    if (chatInfo != null) {
                        hImageConfig = this.mHImageConfig;
                        if (hImageConfig != null) {
                            Intrinsics.checkNotNull(imageView);
                            hImageConfig.loadImg(imageView, avatarUrl, R.mipmap.air_img_avatar, true);
                        }
                        if (textView == null) {
                            textView.setText(chatInfo);
                        }
                    }
                }
                chatInfo = str;
                hImageConfig = this.mHImageConfig;
                if (hImageConfig != null) {
                    Intrinsics.checkNotNull(imageView);
                    hImageConfig.loadImg(imageView, avatarUrl, R.mipmap.air_img_avatar, true);
                }
                if (textView == null) {
                    textView.setText(chatInfo);
                }
            }
        }
        avatarUrl = str;
        if (chatInfo != null) {
            chatInfo = chatInfo.getNickName();
            if (chatInfo != null) {
                hImageConfig = this.mHImageConfig;
                if (hImageConfig != null) {
                    Intrinsics.checkNotNull(imageView);
                    hImageConfig.loadImg(imageView, avatarUrl, R.mipmap.air_img_avatar, true);
                }
                if (textView == null) {
                    textView.setText(chatInfo);
                }
            }
        }
        chatInfo = str;
        hImageConfig = this.mHImageConfig;
        if (hImageConfig != null) {
            Intrinsics.checkNotNull(imageView);
            hImageConfig.loadImg(imageView, avatarUrl, R.mipmap.air_img_avatar, true);
        }
        if (textView == null) {
            textView.setText(chatInfo);
        }
    }
}
