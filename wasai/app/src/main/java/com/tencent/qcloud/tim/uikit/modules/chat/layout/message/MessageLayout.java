package com.tencent.qcloud.tim.uikit.modules.chat.layout.message;

import android.content.Context;
import android.support.p036v7.widget.LinearLayoutManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.qcloud.tim.uikit.component.PopupList;
import com.tencent.qcloud.tim.uikit.component.action.PopActionClickListener;
import com.tencent.qcloud.tim.uikit.component.action.PopMenuAction;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class MessageLayout extends MessageLayoutUI {
    public static final int DATA_CHANGE_TYPE_ADD_BACK = 3;
    public static final int DATA_CHANGE_TYPE_ADD_FRONT = 2;
    public static final int DATA_CHANGE_TYPE_CLEAR = 6;
    public static final int DATA_CHANGE_TYPE_DELETE = 5;
    public static final int DATA_CHANGE_TYPE_LOAD = 1;
    public static final int DATA_CHANGE_TYPE_REFRESH = 0;
    public static final int DATA_CHANGE_TYPE_UPDATE = 4;

    /* loaded from: classes.dex */
    public interface OnEmptySpaceClickListener {
        void onClick();
    }

    /* loaded from: classes.dex */
    public interface OnItemClickListener {
        void onMessageLongClick(View view, int i, MessageInfo messageInfo);

        void onUserIconClick(View view, int i, MessageInfo messageInfo);
    }

    /* loaded from: classes.dex */
    public interface OnLoadMoreHandler {
        void loadMore();
    }

    /* loaded from: classes.dex */
    public interface OnPopActionClickListener {
        void onCopyClick(int i, MessageInfo messageInfo);

        void onDeleteMessageClick(int i, MessageInfo messageInfo);

        void onRevokeMessageClick(int i, MessageInfo messageInfo);

        void onSendMessageClick(MessageInfo messageInfo, boolean z);
    }

    public MessageLayout(Context context) {
        super(context);
    }

    public MessageLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MessageLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.support.p036v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int[] iArr;
        if (motionEvent.getAction() == 1) {
            View findChildViewUnder = findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (findChildViewUnder == null) {
                if (this.mEmptySpaceClickListener != null) {
                    this.mEmptySpaceClickListener.onClick();
                }
            } else if (findChildViewUnder instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) findChildViewUnder;
                int childCount = viewGroup.getChildCount();
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                View view = null;
                int i = childCount - 1;
                while (true) {
                    if (i < 0) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    childAt.getLocationOnScreen(new int[2]);
                    if (rawX >= iArr[0] && rawX <= iArr[0] + childAt.getMeasuredWidth() && rawY >= iArr[1] && rawY <= iArr[1] + childAt.getMeasuredHeight()) {
                        view = childAt;
                        break;
                    }
                    i--;
                }
                if (view == null && this.mEmptySpaceClickListener != null) {
                    this.mEmptySpaceClickListener.onClick();
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void showItemPopMenu(final int i, final MessageInfo messageInfo, View view) {
        initPopActions(messageInfo);
        if (this.mPopActions.size() != 0) {
            final PopupList popupList = new PopupList(getContext());
            ArrayList arrayList = new ArrayList();
            for (PopMenuAction popMenuAction : this.mPopActions) {
                arrayList.add(popMenuAction.getActionName());
            }
            popupList.show(view, arrayList, new PopupList.PopupListListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.1
                @Override // com.tencent.qcloud.tim.uikit.component.PopupList.PopupListListener
                public boolean showPopupList(View view2, View view3, int i2) {
                    return true;
                }

                @Override // com.tencent.qcloud.tim.uikit.component.PopupList.PopupListListener
                public void onPopupListClick(View view2, int i2, int i3) {
                    PopMenuAction popMenuAction2 = MessageLayout.this.mPopActions.get(i3);
                    if (popMenuAction2.getActionClickListener() != null) {
                        popMenuAction2.getActionClickListener().onActionClick(i, messageInfo);
                    }
                }
            });
            postDelayed(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    PopupList popupList2 = popupList;
                    if (popupList2 != null) {
                        popupList2.hidePopupListWindow();
                    }
                }
            }, 10000L);
        }
    }

    private void initPopActions(final MessageInfo messageInfo) {
        if (messageInfo != null) {
            ArrayList arrayList = new ArrayList();
            PopMenuAction popMenuAction = new PopMenuAction();
            if (messageInfo.getMsgType() == 0) {
                popMenuAction.setActionName("复制");
                popMenuAction.setActionClickListener(new PopActionClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.3
                    @Override // com.tencent.qcloud.tim.uikit.component.action.PopActionClickListener
                    public void onActionClick(int i, Object obj) {
                        MessageLayout.this.mOnPopActionClickListener.onCopyClick(i, (MessageInfo) obj);
                    }
                });
                arrayList.add(popMenuAction);
            }
            PopMenuAction popMenuAction2 = new PopMenuAction();
            popMenuAction2.setActionName("删除");
            popMenuAction2.setActionClickListener(new PopActionClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.4
                @Override // com.tencent.qcloud.tim.uikit.component.action.PopActionClickListener
                public void onActionClick(int i, Object obj) {
                    MessageLayout.this.mOnPopActionClickListener.onDeleteMessageClick(i, (MessageInfo) obj);
                }
            });
            arrayList.add(popMenuAction2);
            if (messageInfo.isSelf() && messageInfo.getStatus() == 3) {
                PopMenuAction popMenuAction3 = new PopMenuAction();
                popMenuAction3.setActionName("重发");
                popMenuAction3.setActionClickListener(new PopActionClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.5
                    @Override // com.tencent.qcloud.tim.uikit.component.action.PopActionClickListener
                    public void onActionClick(int i, Object obj) {
                        MessageLayout.this.mOnPopActionClickListener.onSendMessageClick(messageInfo, true);
                    }
                });
                arrayList.add(popMenuAction3);
            }
            this.mPopActions.clear();
            this.mPopActions.addAll(arrayList);
            this.mPopActions.addAll(this.mMorePopActions);
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // android.support.p036v7.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        if (i == 0 && this.mHandler != null) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
            int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            if (findFirstCompletelyVisibleItemPosition == 0 && (findLastCompletelyVisibleItemPosition - findFirstCompletelyVisibleItemPosition) + 1 < getAdapter().getItemCount()) {
                if (getAdapter() instanceof MessageListAdapter) {
                    ((MessageListAdapter) getAdapter()).showLoading();
                }
                this.mHandler.loadMore();
            }
        }
    }

    public void scrollToEnd() {
        if (getAdapter() != null) {
            scrollToPosition(getAdapter().getItemCount() - 1);
        }
    }

    public OnLoadMoreHandler getLoadMoreHandler() {
        return this.mHandler;
    }

    public void setLoadMoreMessageHandler(OnLoadMoreHandler onLoadMoreHandler) {
        this.mHandler = onLoadMoreHandler;
    }

    public OnEmptySpaceClickListener getEmptySpaceClickListener() {
        return this.mEmptySpaceClickListener;
    }

    public void setEmptySpaceClickListener(OnEmptySpaceClickListener onEmptySpaceClickListener) {
        this.mEmptySpaceClickListener = onEmptySpaceClickListener;
    }

    public void setPopActionClickListener(OnPopActionClickListener onPopActionClickListener) {
        this.mOnPopActionClickListener = onPopActionClickListener;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayoutUI
    public void postSetAdapter(MessageListAdapter messageListAdapter) {
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.6
            @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.OnItemClickListener
            public void onMessageLongClick(View view, int i, MessageInfo messageInfo) {
                if (MessageLayout.this.mOnItemClickListener != null) {
                    MessageLayout.this.mOnItemClickListener.onMessageLongClick(view, i, messageInfo);
                }
            }

            @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.MessageLayout.OnItemClickListener
            public void onUserIconClick(View view, int i, MessageInfo messageInfo) {
                if (MessageLayout.this.mOnItemClickListener != null) {
                    MessageLayout.this.mOnItemClickListener.onUserIconClick(view, i, messageInfo);
                }
            }
        });
    }
}
