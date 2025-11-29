package com.tencent.imsdk;

import android.text.TextUtils;
import com.tencent.imsdk.common.ICallback;
import com.tencent.imsdk.common.IMContext;
import com.tencent.imsdk.friendship.FriendshipNativeManager;
import com.tencent.imsdk.friendship.TIMCheckFriendResult;
import com.tencent.imsdk.friendship.TIMFriend;
import com.tencent.imsdk.friendship.TIMFriendCheckInfo;
import com.tencent.imsdk.friendship.TIMFriendGroup;
import com.tencent.imsdk.friendship.TIMFriendPendencyInfo;
import com.tencent.imsdk.friendship.TIMFriendPendencyRequest;
import com.tencent.imsdk.friendship.TIMFriendPendencyResponse;
import com.tencent.imsdk.friendship.TIMFriendRequest;
import com.tencent.imsdk.friendship.TIMFriendResponse;
import com.tencent.imsdk.friendship.TIMFriendResult;
import com.tencent.imsdk.friendship.TIMFriendshipListener;
import com.tencent.imsdk.log.QLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class TIMFriendshipManager {
    private static final String TAG = "TIMFriendshipManager";

    private TIMFriendshipManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class TIMFriendshipManagerHolder {
        private static final TIMFriendshipManager mTIMFriendshipManager = new TIMFriendshipManager();

        private TIMFriendshipManagerHolder() {
        }
    }

    public static TIMFriendshipManager getInstance() {
        return TIMFriendshipManagerHolder.mTIMFriendshipManager;
    }

    public void init() {
        setFriendshipListenerInternal();
        FriendshipNativeManager.initFriendshipModule();
    }

    private void setFriendshipListenerInternal() {
        FriendshipNativeManager.nativeSetFriendshipListener(new TIMFriendshipListener() { // from class: com.tencent.imsdk.TIMFriendshipManager.1
            @Override // com.tencent.imsdk.friendship.TIMFriendshipListener
            public void onAddFriends(List<String> list) {
                QLog.m5692i(TIMFriendshipManager.TAG, "this is onAddFriends");
                final TIMFriendshipListener friendshipListener = TIMManager.getInstance().getUserConfig().getFriendshipListener();
                if (friendshipListener == null) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "onAddFriends, no TIMFriendshipListener found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.TIMFriendshipManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        friendshipListener.onAddFriends(copyOnWriteArrayList);
                    }
                });
            }

            @Override // com.tencent.imsdk.friendship.TIMFriendshipListener
            public void onDelFriends(List<String> list) {
                QLog.m5692i(TIMFriendshipManager.TAG, "this is onDelFriends");
                final TIMFriendshipListener friendshipListener = TIMManager.getInstance().getUserConfig().getFriendshipListener();
                if (friendshipListener == null) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "onDelFriends, no TIMFriendshipListener found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.TIMFriendshipManager.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        friendshipListener.onDelFriends(copyOnWriteArrayList);
                    }
                });
            }

            @Override // com.tencent.imsdk.friendship.TIMFriendshipListener
            public void onFriendProfileUpdate(List<TIMSNSChangeInfo> list) {
                QLog.m5692i(TIMFriendshipManager.TAG, "this is onFriendProfileUpdate");
                final TIMFriendshipListener friendshipListener = TIMManager.getInstance().getUserConfig().getFriendshipListener();
                if (friendshipListener == null) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "onFriendProfileUpdate, no TIMFriendshipListener found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.TIMFriendshipManager.1.3
                    @Override // java.lang.Runnable
                    public void run() {
                        friendshipListener.onFriendProfileUpdate(copyOnWriteArrayList);
                    }
                });
            }

            @Override // com.tencent.imsdk.friendship.TIMFriendshipListener
            public void onAddFriendReqs(List<TIMFriendPendencyInfo> list) {
                QLog.m5692i(TIMFriendshipManager.TAG, "this is onAddFriendReqs");
                final TIMFriendshipListener friendshipListener = TIMManager.getInstance().getUserConfig().getFriendshipListener();
                if (friendshipListener == null) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "onAddFriendReqs, no TIMFriendshipListener found");
                    return;
                }
                final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
                IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.TIMFriendshipManager.1.4
                    @Override // java.lang.Runnable
                    public void run() {
                        friendshipListener.onAddFriendReqs(copyOnWriteArrayList);
                    }
                });
            }
        });
    }

    public void getUsersProfile(List<String> list, boolean z, TIMValueCallBack<List<TIMUserProfile>> tIMValueCallBack) {
        QLog.m5692i(TAG, "getUsersProfile called");
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "getUsersProfile callback is null");
        } else if (list == null || list.isEmpty()) {
            QLog.m5693e(TAG, "getUsersProfile, identifiers is null or empty");
        } else {
            FriendshipNativeManager.nativeGetUsersProfile(list, z, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.2
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "getUsersProfile success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "getUsersProfile fail = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public int getSelfProfile(final TIMValueCallBack<TIMUserProfile> tIMValueCallBack) {
        QLog.m5692i(TAG, "getSelfProfile called");
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "getSelfProfile, callback is null");
            return -1;
        }
        String loginUser = TIMManager.getInstance().getLoginUser();
        if (TextUtils.isEmpty(loginUser)) {
            return -1;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(loginUser);
        getUsersProfile(arrayList, true, new TIMValueCallBack<List<TIMUserProfile>>() { // from class: com.tencent.imsdk.TIMFriendshipManager.3
            @Override // com.tencent.imsdk.TIMValueCallBack
            public void onError(int i, String str) {
                tIMValueCallBack.onError(i, str);
            }

            public void onSuccess(List<TIMUserProfile> list) {
                tIMValueCallBack.onSuccess(list.get(0));
            }
        });
        return 0;
    }

    public TIMUserProfile querySelfProfile() {
        String loginUser = TIMManager.getInstance().getLoginUser();
        if (!TextUtils.isEmpty(loginUser)) {
            return queryUserProfile(loginUser);
        }
        QLog.m5693e(TAG, "querySelfProfile, maybe not login");
        return null;
    }

    public TIMUserProfile queryUserProfile(String str) {
        if (!TextUtils.isEmpty(str)) {
            return FriendshipNativeManager.nativeQueryUserProfile(str);
        }
        QLog.m5693e(TAG, "queryUserProfile identifier is empty!");
        return null;
    }

    public void modifySelfProfile(HashMap<String, Object> hashMap, TIMCallBack tIMCallBack) {
        QLog.m5692i(TAG, "modifySelfProfile called");
        if (hashMap == null || hashMap.size() <= 0) {
            QLog.m5693e(TAG, "modifySelfProfile, profileMap is null or empty");
        } else if (tIMCallBack == null) {
            QLog.m5693e(TAG, "modifySelfProfile callback is null");
        } else {
            FriendshipNativeManager.nativeModifySelfProfile(hashMap, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.4
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "modifySelfProfile success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "modifySelfProfile fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void getFriendList(TIMValueCallBack<List<TIMFriend>> tIMValueCallBack) {
        QLog.m5692i(TAG, "getFriendList called");
        if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "getFriendList callback is null");
        } else {
            FriendshipNativeManager.nativeGetFriendList(new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.5
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "getFriendList success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "getFriendList fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public List<TIMFriend> queryFriendList() {
        QLog.m5692i(TAG, "queryFriendList called");
        return FriendshipNativeManager.nativeQueryFriendList();
    }

    public TIMFriend queryFriend(String str) {
        QLog.m5692i(TAG, "queryFriend called, identifier = " + str);
        if (!TextUtils.isEmpty(str)) {
            return FriendshipNativeManager.nativeQueryFriend(str);
        }
        QLog.m5693e(TAG, "queryFriend, identifier is empty, ignore");
        return null;
    }

    public void addFriend(TIMFriendRequest tIMFriendRequest, TIMValueCallBack<TIMFriendResult> tIMValueCallBack) {
        QLog.m5692i(TAG, "addFriend called");
        if (tIMFriendRequest == null) {
            QLog.m5693e(TAG, "addFriend, timAddFriendRequest is null");
        } else if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "addFriend, cb is null");
        } else {
            if (TextUtils.isEmpty(tIMFriendRequest.getAddSource())) {
                tIMFriendRequest.setAddSource("AddSource_Type_Unknow");
            }
            FriendshipNativeManager.nativeAddFriend(tIMFriendRequest, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.6
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "addFriend success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "addFriend fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void deleteFriends(List<String> list, int i, TIMValueCallBack<List<TIMFriendResult>> tIMValueCallBack) {
        QLog.m5692i(TAG, "delFriend called");
        if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "deleteFriends, identifiers is empty");
            tIMValueCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "duserIDList maybe empty");
        } else if (i != 1 && i != 2) {
            QLog.m5693e(TAG, "deleteFriends, delFriendType must be TIMDelFriendType.TIM_FRIEND_DEL_SINGLE or TIMDelFriendType.TIM_FRIEND_DEL_BOTH");
            tIMValueCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "delFriendType must be TIMDelFriendType.TIM_FRIEND_DEL_SINGLE or TIMDelFriendType.TIM_FRIEND_DEL_BOTH");
        } else if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "deleteFriends, cb is null");
        } else {
            FriendshipNativeManager.nativeDelFriend(list, i, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.7
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "deleteFriends success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i2, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "deleteFriends fail code = " + i2 + ", desc = " + str);
                    super.fail(i2, str);
                }
            });
        }
    }

    public void modifyFriend(String str, HashMap<String, Object> hashMap, TIMCallBack tIMCallBack) {
        QLog.m5692i(TAG, "modifyFriend called");
        if (TextUtils.isEmpty(str)) {
            QLog.m5693e(TAG, "modifyFriend, identifier is empty");
        } else if (hashMap == null || hashMap.size() <= 0) {
            QLog.m5693e(TAG, "modifyFriend, profileMap is null or empty");
        } else if (tIMCallBack == null) {
            QLog.m5693e(TAG, "modifyFriend, cb is null");
        } else {
            FriendshipNativeManager.nativeModifyFriendProfile(str, hashMap, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.8
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "delFriend success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str2) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "delFriend fail code = " + i + ", desc = " + str2);
                    super.fail(i, str2);
                }
            });
        }
    }

    public void doResponse(TIMFriendResponse tIMFriendResponse, TIMValueCallBack<TIMFriendResult> tIMValueCallBack) {
        QLog.m5692i(TAG, "doResponse called");
        if (tIMFriendResponse == null) {
            QLog.m5693e(TAG, "doResponse, response is null");
        } else if (TextUtils.isEmpty(tIMFriendResponse.getIdentifier())) {
            QLog.m5693e(TAG, "doResponse, identifier is empty");
        } else if (tIMFriendResponse.getResponseType() == 0 || tIMFriendResponse.getResponseType() == 1 || tIMFriendResponse.getResponseType() == 2) {
            if (tIMValueCallBack == null) {
                QLog.m5693e(TAG, "doResponse, cb is null");
            }
            FriendshipNativeManager.nativeDoResponse(tIMFriendResponse, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.9
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "doResponse success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "doResponse fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        } else {
            QLog.m5693e(TAG, "doResponse, delFriendType must be TIMFriendResponse.TIM_FRIEND_RESPONSE_AGREE or TIMFriendResponse.TIM_FRIEND_RESPONSE_AGREE_AND_ADD or TIMFriendResponse.TIM_FRIEND_RESPONSE_REJECT");
        }
    }

    public void createFriendGroup(List<String> list, List<String> list2, TIMValueCallBack<List<TIMFriendResult>> tIMValueCallBack) {
        if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "createFriendGroup group name list is empty");
        } else {
            FriendshipNativeManager.nativeCreateGroup(list, list2, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.10
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "createFriendGroup success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "createFriendGroup fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void getFriendGroups(List<String> list, TIMValueCallBack<List<TIMFriendGroup>> tIMValueCallBack) {
        if (list != null && list.size() == 0) {
            list = null;
        }
        FriendshipNativeManager.nativeGetGroup(list, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.11
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(TIMFriendshipManager.TAG, "createFriendGroup success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5693e(TIMFriendshipManager.TAG, "createFriendGroup fail code = " + i + ", desc = " + str);
                super.fail(i, str);
            }
        });
    }

    public void deleteFriendGroup(List<String> list, TIMCallBack tIMCallBack) {
        if (list.size() == 0) {
            QLog.m5693e(TAG, "deleteFriendGroup group name list is empty");
        } else {
            FriendshipNativeManager.nativeDeleteGroup(list, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.12
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "deleteFriendGroup success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "deleteFriendGroup fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void renameFriendGroup(String str, String str2, TIMCallBack tIMCallBack) {
        if (TextUtils.isEmpty(str2)) {
            QLog.m5693e(TAG, "renameFriendGroup new group name is empty");
        } else if (TextUtils.isEmpty(str)) {
            QLog.m5693e(TAG, "renameFriendGroup old group name is empty");
        } else {
            FriendshipNativeManager.nativeRenameFriendGroup(str, str2, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.13
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "renameFriendGroup success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str3) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "renameFriendGroup fail code = " + i + ", desc = " + str3);
                    super.fail(i, str3);
                }
            });
        }
    }

    public void addFriendsToFriendGroup(String str, List<String> list, TIMValueCallBack<List<TIMFriendResult>> tIMValueCallBack) {
        if (TextUtils.isEmpty(str)) {
            QLog.m5693e(TAG, "addFriendsToFriendGroup groupName is empty");
        } else if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "addFriendsToFriendGroup identifiers list is empty");
        } else {
            FriendshipNativeManager.nativeAddFriendsToFriendGroup(str, list, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.14
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "addFriendsToFriendGroup success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str2) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "addFriendsToFriendGroup fail code = " + i + ", desc = " + str2);
                    super.fail(i, str2);
                }
            });
        }
    }

    public void deleteFriendsFromFriendGroup(String str, List<String> list, TIMValueCallBack<List<TIMFriendResult>> tIMValueCallBack) {
        if (TextUtils.isEmpty(str)) {
            QLog.m5693e(TAG, "deleteFriendsFromFriendGroup groupName is empty");
        } else if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "deleteFriendsFromFriendGroup identifiers list is empty");
        } else {
            FriendshipNativeManager.nativeDeleteFriendsFromFriendGroup(str, list, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.15
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "deleteFriendsFromFriendGroup success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str2) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "deleteFriendsFromFriendGroup fail code = " + i + ", desc = " + str2);
                    super.fail(i, str2);
                }
            });
        }
    }

    public void getPendencyList(TIMFriendPendencyRequest tIMFriendPendencyRequest, TIMValueCallBack<TIMFriendPendencyResponse> tIMValueCallBack) {
        if (tIMFriendPendencyRequest == null) {
            QLog.m5693e(TAG, "getPendencyList timFriendPendencyRequest is null");
        } else {
            FriendshipNativeManager.nativeGetPendencyList(tIMFriendPendencyRequest.getTimPendencyGetType(), tIMFriendPendencyRequest.getSeq(), tIMFriendPendencyRequest.getTimestamp(), tIMFriendPendencyRequest.getNumPerPage(), new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.16
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "getPendencyList success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "getPendencyList fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void deletePendency(int i, List<String> list, TIMValueCallBack<List<TIMFriendResult>> tIMValueCallBack) {
        if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "deletePendency identifiers list is empty");
        } else {
            FriendshipNativeManager.nativeDeletePendency(i, list, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.17
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "deletePendency success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i2, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "deletePendency fail code = " + i2 + ", desc = " + str);
                    super.fail(i2, str);
                }
            });
        }
    }

    public void pendencyReport(long j, TIMCallBack tIMCallBack) {
        FriendshipNativeManager.nativePendencyReport(j, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.18
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(TIMFriendshipManager.TAG, "deletePendency success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5693e(TIMFriendshipManager.TAG, "deletePendency fail code = " + i + ", desc = " + str);
                super.fail(i, str);
            }
        });
    }

    public void getBlackList(TIMValueCallBack<List<TIMFriend>> tIMValueCallBack) {
        FriendshipNativeManager.nativeGetBlackList(new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.19
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(TIMFriendshipManager.TAG, "getBlackList success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5693e(TIMFriendshipManager.TAG, "getBlackList fail code = " + i + ", desc = " + str);
                super.fail(i, str);
            }
        });
    }

    public void addBlackList(List<String> list, TIMValueCallBack<List<TIMFriendResult>> tIMValueCallBack) {
        if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "addBlackList identifiers list is empty");
        } else {
            FriendshipNativeManager.nativeAddBlackList(list, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.20
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "addBlackList success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "addBlackList fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void deleteBlackList(List<String> list, TIMValueCallBack<List<TIMFriendResult>> tIMValueCallBack) {
        if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "deleteBlackList identifiers list is empty");
        } else if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "deleteBlackList callback is null");
        } else {
            FriendshipNativeManager.nativeDeleteBlackList(list, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.21
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "deleteBlackList success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "deleteBlackList fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void checkFriends(TIMFriendCheckInfo tIMFriendCheckInfo, TIMValueCallBack<List<TIMCheckFriendResult>> tIMValueCallBack) {
        if (tIMFriendCheckInfo == null) {
            QLog.m5693e(TAG, "checkFriends checkInfo is null!");
        } else if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "checkFriends callback is null!");
        } else {
            FriendshipNativeManager.nativeCheckFriends(tIMFriendCheckInfo, new ICallback(tIMValueCallBack) { // from class: com.tencent.imsdk.TIMFriendshipManager.22
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(TIMFriendshipManager.TAG, "checkFriends success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(TIMFriendshipManager.TAG, "checkFriends fail code = " + i + ", desc = " + str);
                    super.fail(i, str);
                }
            });
        }
    }
}
