package com.seven.movie.im.mvp.presenter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.im.bean.ChatInfo;
import com.seven.movie.im.mvp.model.db.mrg.ChatListMgr;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"com/seven/movie/im/mvp/presenter/ChatListPresenterNew$receiveNewInfo$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "Lcom/seven/movie/commonservice/im/bean/ChatInfo;", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatListPresenterNew$receiveNewInfo$1 implements NetModelCallback<List<ChatInfo>> {
    final /* synthetic */ ChatListPresenterNew this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ChatListPresenterNew$receiveNewInfo$1(ChatListPresenterNew chatListPresenterNew) {
        this.this$0 = chatListPresenterNew;
    }

    public void onFail(@Nullable String str) {
        this.this$0.mStatusViewUse.showNoNextPage(6);
    }

    public void onSuccess(@Nullable List<ChatInfo> list) {
        if (list != null && list.size() > 1) {
            CollectionsKt.sortWith(list, new ChatListPresenterNew$receiveNewInfo$1$onSuccess$$inlined$sortByDescending$1());
        }
        this.this$0.mStatusViewUse.showHasNextPage(this.this$0.requestDataType);
        BaseQuickAdapter access$getMAdapter$p = this.this$0.mAdapter;
        Intrinsics.checkNotNullExpressionValue(access$getMAdapter$p, "mAdapter");
        List data = access$getMAdapter$p.getData();
        if (data != null) {
            Collection asMutableList = TypeIntrinsics.asMutableList(data);
            if (ArrayUtils.isEmpty(asMutableList)) {
                this.this$0.handlerResponse(2, list);
                this.this$0.mStatusViewUse.showNoNextPage(6);
                return;
            }
            Map toMap;
            int intValue;
            ChatInfo chatInfo;
            HEditBean hEditBean;
            BaseQuickAdapter access$getMAdapter$p2;
            List data2;
            HEditHelper access$getMHEditHelper$p;
            int intValue2;
            ChatInfo chatInfo2;
            HEditBean hEditBean2;
            HEditHelper access$getMHEditHelper$p2;
            List arrayList = new ArrayList();
            arrayList.addAll(asMutableList);
            ChatListMgr mChatListMgr = this.this$0.getMChatListMgr();
            if (mChatListMgr != null) {
                if (list == null) {
                    list = new ArrayList();
                }
                list = mChatListMgr.modifyChatList(list, arrayList);
            } else {
                list = null;
            }
            if (list != null) {
                Iterable toList = MapsKt.toList(list);
                if (toList != null) {
                    toList = CollectionsKt.sortedWith(toList, new ChatListPresenterNew$receiveNewInfo$1$onSuccess$$inlined$sortedBy$1());
                    if (toList != null) {
                        toMap = MapsKt.toMap(toList);
                        if (toMap != null) {
                            for (Entry entry : r1.entrySet()) {
                                intValue = ((Number) entry.getKey()).intValue();
                                chatInfo = (ChatInfo) entry.getValue();
                                if (intValue >= 0) {
                                    hEditBean = new HEditBean();
                                    hEditBean.setSelect(false);
                                    hEditBean.setData(chatInfo);
                                    access$getMAdapter$p2 = this.this$0.mAdapter;
                                    if (access$getMAdapter$p2 != null) {
                                        data2 = access$getMAdapter$p2.getData();
                                        if (data2 != null) {
                                            data2.remove(intValue);
                                        }
                                    }
                                    this.this$0.mAdapter.addData(0, hEditBean);
                                    access$getMHEditHelper$p = this.this$0.mHEditHelper;
                                    if (access$getMHEditHelper$p != null) {
                                        access$getMHEditHelper$p.removeEditData(intValue);
                                    }
                                    access$getMHEditHelper$p = this.this$0.mHEditHelper;
                                    if (access$getMHEditHelper$p != null) {
                                        access$getMHEditHelper$p.addEditDataHead(hEditBean);
                                    }
                                }
                            }
                            for (Entry entry2 : r1.entrySet()) {
                                intValue2 = ((Number) entry2.getKey()).intValue();
                                chatInfo2 = (ChatInfo) entry2.getValue();
                                if (intValue2 < 0) {
                                    hEditBean2 = new HEditBean();
                                    hEditBean2.setSelect(false);
                                    hEditBean2.setData(chatInfo2);
                                    this.this$0.mAdapter.addData(0, hEditBean2);
                                    access$getMHEditHelper$p2 = this.this$0.mHEditHelper;
                                    if (access$getMHEditHelper$p2 != null) {
                                        access$getMHEditHelper$p2.addEditDataHead(hEditBean2);
                                    }
                                }
                            }
                            if (!(list == null || (list.isEmpty() ^ 1) == null)) {
                                this.this$0.mAdapter.notifyDataSetChanged();
                            }
                            this.this$0.mStatusViewUse.showNoNextPage(6);
                            return;
                        }
                    }
                }
            }
            toMap = new LinkedHashMap();
            for (Entry entry3 : r1.entrySet()) {
                intValue = ((Number) entry3.getKey()).intValue();
                chatInfo = (ChatInfo) entry3.getValue();
                if (intValue >= 0) {
                    hEditBean = new HEditBean();
                    hEditBean.setSelect(false);
                    hEditBean.setData(chatInfo);
                    access$getMAdapter$p2 = this.this$0.mAdapter;
                    if (access$getMAdapter$p2 != null) {
                        data2 = access$getMAdapter$p2.getData();
                        if (data2 != null) {
                            data2.remove(intValue);
                        }
                    }
                    this.this$0.mAdapter.addData(0, hEditBean);
                    access$getMHEditHelper$p = this.this$0.mHEditHelper;
                    if (access$getMHEditHelper$p != null) {
                        access$getMHEditHelper$p.removeEditData(intValue);
                    }
                    access$getMHEditHelper$p = this.this$0.mHEditHelper;
                    if (access$getMHEditHelper$p != null) {
                        access$getMHEditHelper$p.addEditDataHead(hEditBean);
                    }
                }
            }
            for (Entry entry22 : r1.entrySet()) {
                intValue2 = ((Number) entry22.getKey()).intValue();
                chatInfo2 = (ChatInfo) entry22.getValue();
                if (intValue2 < 0) {
                    hEditBean2 = new HEditBean();
                    hEditBean2.setSelect(false);
                    hEditBean2.setData(chatInfo2);
                    this.this$0.mAdapter.addData(0, hEditBean2);
                    access$getMHEditHelper$p2 = this.this$0.mHEditHelper;
                    if (access$getMHEditHelper$p2 != null) {
                        access$getMHEditHelper$p2.addEditDataHead(hEditBean2);
                    }
                }
            }
            this.this$0.mAdapter.notifyDataSetChanged();
            this.this$0.mStatusViewUse.showNoNextPage(6);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<com.seven.movie.common.mvp.model.entity.HEditBean<com.seven.movie.commonservice.im.bean.ChatInfo>>");
    }
}
