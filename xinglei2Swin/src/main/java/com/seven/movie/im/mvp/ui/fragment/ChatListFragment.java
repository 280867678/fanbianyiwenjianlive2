package com.seven.movie.im.mvp.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBasePageFragment;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.view.HEditListView;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.contract.ChatListContract$View;
import com.seven.movie.im.mvp.presenter.ChatListPresenterNew;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0014J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u0010 \u001a\u00020\u0015H\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\u0012\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0016\u0010%\u001a\u00020\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020+H\u0016J\b\u0010,\u001a\u00020\u0015H\u0016J\b\u0010-\u001a\u00020\u0015H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/seven/movie/im/mvp/ui/fragment/ChatListFragment;", "Lcom/seven/movie/common/base/HLWBasePageFragment;", "Lcom/seven/movie/im/mvp/presenter/ChatListPresenterNew;", "Lcom/seven/movie/im/mvp/contract/ChatListContract$View;", "()V", "chatListEditView", "Lcom/seven/movie/common/view/HEditListView;", "getChatListEditView", "()Lcom/seven/movie/common/view/HEditListView;", "setChatListEditView", "(Lcom/seven/movie/common/view/HEditListView;)V", "editChatList", "", "getEditChatList", "()Z", "setEditChatList", "(Z)V", "isViewInit", "getDataSize", "", "initTitleBarView", "", "initView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initWidget", "onPause", "onResume", "onStop", "setData", "data", "", "setEditOperation", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "setupFragmentComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showDeleteSuccess", "showSelectView", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListFragment extends HLWBasePageFragment<ChatListPresenterNew> implements ChatListContract$View {
    private HashMap _$_findViewCache;
    @Nullable
    private HEditListView chatListEditView;
    private boolean editChatList;
    private boolean isViewInit;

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
        if (view == null) {
            view = getView();
            if (view == null) {
                return null;
            }
            view = view.findViewById(i);
            this._$_findViewCache.put(Integer.valueOf(i), view);
        }
        return view;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final boolean getEditChatList() {
        return this.editChatList;
    }

    public final void setEditChatList(boolean z) {
        this.editChatList = z;
    }

    @Nullable
    public final HEditListView getChatListEditView() {
        return this.chatListEditView;
    }

    public final void setChatListEditView(@Nullable HEditListView hEditListView) {
        this.chatListEditView = hEditListView;
    }

    public void setupFragmentComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.mPresenter = new ChatListPresenterNew(new ChatListFragment$setupFragmentComponent$1(), this);
    }

    @Nullable
    public View initView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.activity_chat_list, viewGroup, false);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void initWidget() {
        super.initWidget();
        this.chatListEditView = (HEditListView) findViewById(R.id.helv_chat_list_edit);
    }

    public void setData(@Nullable Object obj) {
        if (obj != null) {
            if (((Boolean) obj).booleanValue() != null) {
                obj = this.chatListEditView;
                if (obj != null) {
                    obj.showEdit();
                }
            } else {
                obj = this.chatListEditView;
                if (obj != null) {
                    obj.cancelEdit();
                }
            }
        }
    }

    public void onResume() {
        super.onResume();
        ChatListPresenterNew chatListPresenterNew = (ChatListPresenterNew) this.mPresenter;
        if (chatListPresenterNew != null) {
            chatListPresenterNew.setCurrentActivity(true);
        }
        if (this.isViewInit) {
            chatListPresenterNew = (ChatListPresenterNew) this.mPresenter;
            if (chatListPresenterNew != null) {
                chatListPresenterNew.refreshMsgCount();
            }
            chatListPresenterNew = (ChatListPresenterNew) this.mPresenter;
            if (chatListPresenterNew != null) {
                chatListPresenterNew.fetchNewChat(false);
                return;
            }
            return;
        }
        this.isViewInit = true;
    }

    public void onStop() {
        super.onStop();
    }

    public void onPause() {
        super.onPause();
        ChatListPresenterNew chatListPresenterNew = (ChatListPresenterNew) this.mPresenter;
        if (chatListPresenterNew != null) {
            chatListPresenterNew.setCurrentActivity(false);
        }
    }

    public void setEditOperation(@NotNull HEditHelper<ChatInfo> hEditHelper) {
        Intrinsics.checkNotNullParameter(hEditHelper, "hEditHelper");
        HEditListView hEditListView = this.chatListEditView;
        if (hEditListView != null) {
            hEditListView.setEditOperation(hEditHelper);
        }
    }

    public void showSelectView() {
        HEditListView hEditListView = this.chatListEditView;
        if (hEditListView != null) {
            hEditListView.showSelectView();
        }
    }

    public void showDeleteSuccess() {
        HEditListView hEditListView = this.chatListEditView;
        if (hEditListView != null) {
            hEditListView.showEdit();
        }
    }

    public final int getDataSize() {
        BaseQuickAdapter baseQuickAdapter = this.mAdapter;
        Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "mAdapter");
        return baseQuickAdapter.getData().size();
    }
}
