package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.lxj.xpopup.core.AttachPopupView;
import com.seven.movie.commonres.widget.SwitchButton;
import com.seven.movie.commonservice.dialog.service.ChatMoreListener;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020$H\u0014J\b\u0010%\u001a\u00020\"H\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006&"}, m104d2 = {"Lcom/seven/movie/dialog/view/ChatMorePopView;", "Lcom/lxj/xpopup/core/AttachPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "chatMoreListener", "Lcom/seven/movie/commonservice/dialog/service/ChatMoreListener;", "getChatMoreListener", "()Lcom/seven/movie/commonservice/dialog/service/ChatMoreListener;", "setChatMoreListener", "(Lcom/seven/movie/commonservice/dialog/service/ChatMoreListener;)V", "isBlackout", "", "()Z", "setBlackout", "(Z)V", "isBlackoutChange", "setBlackoutChange", "sbChatMoreBlackout", "Lcom/seven/movie/commonres/widget/SwitchButton;", "getSbChatMoreBlackout", "()Lcom/seven/movie/commonres/widget/SwitchButton;", "setSbChatMoreBlackout", "(Lcom/seven/movie/commonres/widget/SwitchButton;)V", "tvChatMoreFromUser", "Landroid/widget/TextView;", "getTvChatMoreFromUser", "()Landroid/widget/TextView;", "setTvChatMoreFromUser", "(Landroid/widget/TextView;)V", "tvChatMoreReport", "getTvChatMoreReport", "setTvChatMoreReport", "dismiss", "", "getImplLayoutId", "", "init", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class ChatMorePopView extends AttachPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private ChatMoreListener chatMoreListener;
    private boolean isBlackout;
    private boolean isBlackoutChange;
    @Nullable
    private SwitchButton sbChatMoreBlackout;
    @Nullable
    private TextView tvChatMoreFromUser;
    @Nullable
    private TextView tvChatMoreReport;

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
    public ChatMorePopView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final TextView getTvChatMoreFromUser() {
        return this.tvChatMoreFromUser;
    }

    public final void setTvChatMoreFromUser(@Nullable TextView textView) {
        this.tvChatMoreFromUser = textView;
    }

    @Nullable
    public final SwitchButton getSbChatMoreBlackout() {
        return this.sbChatMoreBlackout;
    }

    public final void setSbChatMoreBlackout(@Nullable SwitchButton switchButton) {
        this.sbChatMoreBlackout = switchButton;
    }

    @Nullable
    public final TextView getTvChatMoreReport() {
        return this.tvChatMoreReport;
    }

    public final void setTvChatMoreReport(@Nullable TextView textView) {
        this.tvChatMoreReport = textView;
    }

    @Nullable
    public final ChatMoreListener getChatMoreListener() {
        return this.chatMoreListener;
    }

    public final void setChatMoreListener(@Nullable ChatMoreListener chatMoreListener) {
        this.chatMoreListener = chatMoreListener;
    }

    public final boolean isBlackout() {
        return this.isBlackout;
    }

    public final void setBlackout(boolean z) {
        this.isBlackout = z;
    }

    public final boolean isBlackoutChange() {
        return this.isBlackoutChange;
    }

    public final void setBlackoutChange(boolean z) {
        this.isBlackoutChange = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_attach_popup_chat_more;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.tvChatMoreFromUser = (TextView) findViewById(C4417R.C4422id.tv_chat_more_from_user);
        this.sbChatMoreBlackout = (SwitchButton) findViewById(C4417R.C4422id.sb_chat_more_blackout);
        this.tvChatMoreReport = (TextView) findViewById(C4417R.C4422id.tv_chat_more_report);
        SwitchButton switchButton = this.sbChatMoreBlackout;
        if (switchButton != null) {
            switchButton.setChecked(this.isBlackout);
        }
        this.isBlackoutChange = this.isBlackout;
        TextView textView = this.tvChatMoreFromUser;
        if (textView != null) {
            textView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.ChatMorePopView$init$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    ChatMoreListener chatMoreListener = ChatMorePopView.this.getChatMoreListener();
                    if (chatMoreListener != null) {
                        chatMoreListener.viewUser();
                    }
                    ChatMorePopView.this.dismiss();
                }
            });
        }
        SwitchButton switchButton2 = this.sbChatMoreBlackout;
        if (switchButton2 != null) {
            switchButton2.setOnCheckedChangeListener(new SwitchButton.OnCheckedChangeListener() { // from class: com.seven.movie.dialog.view.ChatMorePopView$init$2
                @Override // com.seven.movie.commonres.widget.SwitchButton.OnCheckedChangeListener
                public final void onCheckedChanged(SwitchButton switchButton3, boolean z) {
                    ChatMorePopView.this.setBlackoutChange(z);
                }
            });
        }
        TextView textView2 = this.tvChatMoreReport;
        if (textView2 != null) {
            textView2.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.ChatMorePopView$init$3
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@Nullable View view) {
                    ChatMoreListener chatMoreListener = ChatMorePopView.this.getChatMoreListener();
                    if (chatMoreListener != null) {
                        chatMoreListener.reportUser();
                    }
                    ChatMorePopView.this.dismiss();
                }
            });
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        ChatMoreListener chatMoreListener;
        super.dismiss();
        boolean z = this.isBlackout;
        if (z != this.isBlackoutChange && (chatMoreListener = this.chatMoreListener) != null) {
            chatMoreListener.toBlackoutUser(!z);
        }
    }
}
