package com.tencent.imsdk.group;

import android.text.TextUtils;
import com.tencent.imsdk.BaseConstants;
import com.tencent.imsdk.TIMCallBack;
import com.tencent.imsdk.TIMGroupEventListener;
import com.tencent.imsdk.TIMGroupManager;
import com.tencent.imsdk.TIMGroupMemberInfo;
import com.tencent.imsdk.TIMGroupTipsElem;
import com.tencent.imsdk.TIMGroupTipsElemGroupInfo;
import com.tencent.imsdk.TIMManager;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.imsdk.common.ICallback;
import com.tencent.imsdk.common.IMContext;
import com.tencent.imsdk.ext.group.TIMGroupBaseInfo;
import com.tencent.imsdk.ext.group.TIMGroupDetailInfo;
import com.tencent.imsdk.ext.group.TIMGroupDetailInfoResult;
import com.tencent.imsdk.ext.group.TIMGroupMemberResult;
import com.tencent.imsdk.ext.group.TIMGroupMemberRoleFilter;
import com.tencent.imsdk.ext.group.TIMGroupMemberSucc;
import com.tencent.imsdk.ext.group.TIMGroupPendencyGetParam;
import com.tencent.imsdk.ext.group.TIMGroupPendencyGetType;
import com.tencent.imsdk.ext.group.TIMGroupPendencyHandledStatus;
import com.tencent.imsdk.ext.group.TIMGroupPendencyItem;
import com.tencent.imsdk.ext.group.TIMGroupPendencyListGetSucc;
import com.tencent.imsdk.ext.group.TIMGroupPendencyOperationType;
import com.tencent.imsdk.log.QLog;
import java.util.List;

/* loaded from: classes.dex */
public class GroupBaseManager {
    private static final String TAG = "BaseGroupManager";
    private static final GroupBaseManager instance = new GroupBaseManager();

    private GroupBaseManager() {
    }

    public static GroupBaseManager getInstance() {
        return instance;
    }

    public void createGroup(TIMGroupManager.CreateGroupParam createGroupParam, TIMValueCallBack tIMValueCallBack) {
        GroupNativeManager.nativeCreateGroup(createGroupParam.getGroupType(), createGroupParam.getGroupId(), createGroupParam.getGroupName(), createGroupParam.getNotification(), createGroupParam.getIntroduction(), createGroupParam.getFaceUrl(), createGroupParam.getAddOption() == null ? -1L : createGroupParam.getAddOption().getValue(), createGroupParam.getMaxMemberNum(), createGroupParam.getMembers(), createGroupParam.getCustomInfo(), new ICallback<String>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.1
            public void done(String str) {
                QLog.m5692i(GroupBaseManager.TAG, "createGroup success, groupid: " + str);
                super.done((C41121) str);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5692i(GroupBaseManager.TAG, "createGroup fail: " + i + ":" + str);
                super.fail(i, str);
            }
        });
    }

    public void deleteGroup(String str, TIMCallBack tIMCallBack) {
        GroupNativeManager.nativeDeleteGroup(str, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.2
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(GroupBaseManager.TAG, "deleteGroup success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str2) {
                QLog.m5692i(GroupBaseManager.TAG, "deleteGroup fail: " + i + ":" + str2);
                super.fail(i, str2);
            }
        });
    }

    public void applyJoinGroup(String str, String str2, TIMCallBack tIMCallBack) {
        GroupNativeManager.nativeJoinGroup(str, str2, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.3
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(GroupBaseManager.TAG, "applyJoinGroup success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str3) {
                QLog.m5692i(GroupBaseManager.TAG, "applyJoinGroup fail: " + i + ":" + str3);
                super.fail(i, str3);
            }
        });
    }

    public void quitGroup(String str, TIMCallBack tIMCallBack) {
        GroupNativeManager.nativeQuitGroup(str, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.4
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(GroupBaseManager.TAG, "quitGroup success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str2) {
                QLog.m5692i(GroupBaseManager.TAG, "quitGroup fail: " + i + ":" + str2);
                super.fail(i, str2);
            }
        });
    }

    public void deleteGroupMember(TIMGroupManager.DeleteMemberParam deleteMemberParam, TIMValueCallBack<List<TIMGroupMemberResult>> tIMValueCallBack) {
        if (tIMValueCallBack != null && deleteMemberParam != null && deleteMemberParam.isValid()) {
            GroupNativeManager.nativeDeleteGroupMember(deleteMemberParam.getGroupId(), deleteMemberParam.getMembers(), deleteMemberParam.getReason(), new ICallback<List<TIMGroupMemberResult>>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.5
                public void done(List<TIMGroupMemberResult> list) {
                    QLog.m5692i(GroupBaseManager.TAG, "deleteGroupMember success");
                    super.done((C41285) list);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5692i(GroupBaseManager.TAG, "deleteGroupMember fail: " + i + ":" + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void inviteGroupMember(String str, List<String> list, TIMValueCallBack<List<TIMGroupMemberResult>> tIMValueCallBack) {
        GroupNativeManager.nativeInviteGroupMember(str, list, "", new ICallback<List<TIMGroupMemberResult>>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.6
            public void done(List<TIMGroupMemberResult> list2) {
                QLog.m5692i(GroupBaseManager.TAG, "inviteGroupMember success");
                super.done((C41296) list2);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str2) {
                QLog.m5692i(GroupBaseManager.TAG, "inviteGroupMember fail: " + i + ":" + str2);
                super.fail(i, str2);
            }
        });
    }

    public void getGroupList(TIMValueCallBack<List<TIMGroupBaseInfo>> tIMValueCallBack) {
        GroupNativeManager.nativeGetJoinedGroups(new ICallback<List<TIMGroupBaseInfo>>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.7
            public void done(List<TIMGroupBaseInfo> list) {
                QLog.m5692i(GroupBaseManager.TAG, "getJoinedGroup success");
                super.done((C41307) list);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5692i(GroupBaseManager.TAG, "getJoinedGroup fail: " + i + ":" + str);
                super.fail(i, str);
            }
        });
    }

    public void modifyGroupInfo(TIMGroupManager.ModifyGroupInfoParam modifyGroupInfoParam, TIMCallBack tIMCallBack) {
        if (tIMCallBack == null) {
            QLog.m5693e(TAG, "modifyGroupInfo ignore, callback is null");
        } else if (modifyGroupInfoParam == null || !modifyGroupInfoParam.isValid()) {
            QLog.m5693e(TAG, "modifyGroupInfo param is null or invalid");
        } else {
            GroupNativeManager.nativeSetGroupInfo(modifyGroupInfoParam.getFlags(), modifyGroupInfoParam.getGroupId(), modifyGroupInfoParam.getGroupName(), modifyGroupInfoParam.getNotification(), modifyGroupInfoParam.getIntroduction(), modifyGroupInfoParam.getFaceUrl(), modifyGroupInfoParam.getAddOption().getValue(), modifyGroupInfoParam.getMaxMemberNum(), modifyGroupInfoParam.isVisable(), modifyGroupInfoParam.isSearchable(), modifyGroupInfoParam.isSilenceAll(), modifyGroupInfoParam.getCustomInfo(), new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.8
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(GroupBaseManager.TAG, "modifyGroupInfo success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(GroupBaseManager.TAG, "modifyGroupInfo fail: " + i + ":" + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public void modifyGroupOwner(String str, String str2, TIMCallBack tIMCallBack) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            QLog.m5693e(TAG, "modifyGroupOwner, group id or identifier is empty!");
        } else {
            GroupNativeManager.nativeModifyGroupOwner(str, str2, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.9
                @Override // com.tencent.imsdk.common.ICallback
                public void done(Object obj) {
                    QLog.m5692i(GroupBaseManager.TAG, "modifyGroupOwner success");
                    super.done(obj);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str3) {
                    QLog.m5693e(GroupBaseManager.TAG, "modifyGroupOwner fail: " + i + ":" + str3);
                    super.fail(i, str3);
                }
            });
        }
    }

    public void getGroupInfo(List<String> list, TIMValueCallBack<List<TIMGroupDetailInfoResult>> tIMValueCallBack) {
        if (list == null || list.size() == 0) {
            QLog.m5693e(TAG, "getGroupDetailInfo fail: groupIdList is empty");
        } else if (tIMValueCallBack == null) {
            QLog.m5693e(TAG, "getGroupDetailInfo fail: callback is null");
        } else {
            GroupNativeManager.nativeGetGroupsInfo(list, new ICallback<List<TIMGroupDetailInfoResult>>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.10
                public void done(List<TIMGroupDetailInfoResult> list2) {
                    QLog.m5692i(GroupBaseManager.TAG, "nativeGetGroupsInfo success");
                    super.done((C411310) list2);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str) {
                    QLog.m5693e(GroupBaseManager.TAG, "nativeGetGroupsInfo fail: " + i + ":" + str);
                    super.fail(i, str);
                }
            });
        }
    }

    public TIMGroupDetailInfo queryGroupInfo(String str) {
        if (!TextUtils.isEmpty(str)) {
            return GroupNativeManager.nativeQueryGroupInfo(str);
        }
        QLog.m5693e(TAG, "queryGroupInfo, groupId is empty");
        return null;
    }

    public void modifyMemberInfo(TIMGroupManager.ModifyMemberInfoParam modifyMemberInfoParam, TIMCallBack tIMCallBack) {
        GroupNativeManager.nativeSetGroupMemberInfo(modifyMemberInfoParam.getFlags(), modifyMemberInfoParam.getGroupId(), modifyMemberInfoParam.getIdentifier(), modifyMemberInfoParam.getNameCard(), modifyMemberInfoParam.getReceiveMessageOpt().getValue(), modifyMemberInfoParam.getRoleType(), modifyMemberInfoParam.getSilence(), modifyMemberInfoParam.getCustomInfo(), new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.11
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(GroupBaseManager.TAG, "modifyMemberInfo success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5692i(GroupBaseManager.TAG, "modifyMemberInfo fail: " + i + ":" + str);
                super.fail(i, str);
            }
        });
    }

    public void getGroupMembers(String str, TIMValueCallBack<List<TIMGroupMemberInfo>> tIMValueCallBack) {
        GroupNativeManager.nativeGetGroupMembers(str, new ICallback<List<TIMGroupMemberInfo>>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.12
            public void done(List<TIMGroupMemberInfo> list) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupMembers success");
                super.done((C411512) list);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str2) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupMembers fail: " + i + ":" + str2);
                super.fail(i, str2);
            }
        });
    }

    public void getGroupMembersInfo(String str, List<String> list, TIMValueCallBack<List<TIMGroupMemberInfo>> tIMValueCallBack) {
        GroupNativeManager.nativeGetGroupMembersInfo(str, list, new ICallback<List<TIMGroupMemberInfo>>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.13
            public void done(List<TIMGroupMemberInfo> list2) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupMembersInfo success");
                super.done((C411613) list2);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str2) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupMembers fail: " + i + ":" + str2);
                super.fail(i, str2);
            }
        });
    }

    public void getGroupSelfInfo(String str, String str2, TIMValueCallBack<TIMGroupMemberInfo> tIMValueCallBack) {
        GroupNativeManager.nativeGetGroupSelfInfo(str, str2, new ICallback<TIMGroupMemberInfo>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.14
            public void done(TIMGroupMemberInfo tIMGroupMemberInfo) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupSelfInfo success");
                super.done((C411714) tIMGroupMemberInfo);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str3) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupSelfInfo fail: " + i + ":" + str3);
                super.fail(i, str3);
            }
        });
    }

    public void getGroupPendencyList(TIMGroupPendencyGetParam tIMGroupPendencyGetParam, TIMValueCallBack<TIMGroupPendencyListGetSucc> tIMValueCallBack) {
        GroupNativeManager.nativeGetGroupPendencies(tIMGroupPendencyGetParam.getTimestamp(), tIMGroupPendencyGetParam.getNumPerPage(), new ICallback<TIMGroupPendencyListGetSucc>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.15
            public void done(TIMGroupPendencyListGetSucc tIMGroupPendencyListGetSucc) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupPendencyList success");
                super.done((C411815) tIMGroupPendencyListGetSucc);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5692i(GroupBaseManager.TAG, "getGroupPendencyList fail: " + i + ":" + str);
                super.fail(i, str);
            }
        });
    }

    public void reportGroupPendency(long j, TIMCallBack tIMCallBack) {
        GroupNativeManager.nativeReportGroupPendencies(j, new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.16
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(GroupBaseManager.TAG, "reportGroupPendency success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str) {
                QLog.m5692i(GroupBaseManager.TAG, "reportGroupPendency fail: " + i + ":" + str);
                super.fail(i, str);
            }
        });
    }

    public void acceptPendency(TIMGroupPendencyItem tIMGroupPendencyItem, String str, TIMCallBack tIMCallBack) {
        tIMGroupPendencyItem.setHandledMsg(str);
        GroupNativeManager.nativeAcceptPendency(tIMGroupPendencyItem.getGroupId(), -1L, tIMGroupPendencyItem.getFromUser(), -1L, tIMGroupPendencyItem.getToUser(), tIMGroupPendencyItem.getAddTime(), (tIMGroupPendencyItem.getPendencyType() == null ? TIMGroupPendencyGetType.APPLY_BY_SELF : tIMGroupPendencyItem.getPendencyType()).getValue(), (tIMGroupPendencyItem.getOperationType() == null ? TIMGroupPendencyOperationType.REFUSE : tIMGroupPendencyItem.getOperationType()).getValue(), (tIMGroupPendencyItem.getHandledStatus() == null ? TIMGroupPendencyHandledStatus.NOT_HANDLED : tIMGroupPendencyItem.getHandledStatus()).getValue(), tIMGroupPendencyItem.getRequestMsg(), tIMGroupPendencyItem.getRequestUserData(), tIMGroupPendencyItem.getHandledMsg(), tIMGroupPendencyItem.getHandledUserData(), tIMGroupPendencyItem.getKey() == null ? null : new String(tIMGroupPendencyItem.getKey()), tIMGroupPendencyItem.getAuth() == null ? null : new String(tIMGroupPendencyItem.getAuth()), tIMGroupPendencyItem.getIdentifer(), tIMGroupPendencyItem.getHandledMsg(), new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.17
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(GroupBaseManager.TAG, "acceptPendency success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str2) {
                QLog.m5692i(GroupBaseManager.TAG, "acceptPendency fail: " + i + ":" + str2);
                super.fail(i, str2);
            }
        });
    }

    public void refusePendency(TIMGroupPendencyItem tIMGroupPendencyItem, String str, TIMCallBack tIMCallBack) {
        tIMGroupPendencyItem.setHandledMsg(str);
        GroupNativeManager.nativeRefusePendency(tIMGroupPendencyItem.getGroupId(), -1L, tIMGroupPendencyItem.getFromUser(), -1L, tIMGroupPendencyItem.getToUser(), tIMGroupPendencyItem.getAddTime(), (tIMGroupPendencyItem.getPendencyType() == null ? TIMGroupPendencyGetType.APPLY_BY_SELF : tIMGroupPendencyItem.getPendencyType()).getValue(), (tIMGroupPendencyItem.getOperationType() == null ? TIMGroupPendencyOperationType.REFUSE : tIMGroupPendencyItem.getOperationType()).getValue(), (tIMGroupPendencyItem.getHandledStatus() == null ? TIMGroupPendencyHandledStatus.NOT_HANDLED : tIMGroupPendencyItem.getHandledStatus()).getValue(), tIMGroupPendencyItem.getRequestMsg(), tIMGroupPendencyItem.getRequestUserData(), tIMGroupPendencyItem.getHandledMsg(), tIMGroupPendencyItem.getHandledUserData(), tIMGroupPendencyItem.getKey() == null ? null : new String(tIMGroupPendencyItem.getKey()), tIMGroupPendencyItem.getAuth() == null ? null : new String(tIMGroupPendencyItem.getAuth()), tIMGroupPendencyItem.getIdentifer(), tIMGroupPendencyItem.getHandledMsg(), new ICallback(tIMCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.18
            @Override // com.tencent.imsdk.common.ICallback
            public void done(Object obj) {
                QLog.m5692i(GroupBaseManager.TAG, "refusePendency success");
                super.done(obj);
            }

            @Override // com.tencent.imsdk.common.ICallback
            public void fail(int i, String str2) {
                QLog.m5692i(GroupBaseManager.TAG, "refusePendency fail: " + i + ":" + str2);
                super.fail(i, str2);
            }
        });
    }

    public void getGroupMembersByFilter(String str, long j, TIMGroupMemberRoleFilter tIMGroupMemberRoleFilter, List<String> list, long j2, TIMValueCallBack<TIMGroupMemberSucc> tIMValueCallBack) {
        if (tIMValueCallBack != null) {
            if (TextUtils.isEmpty(str) || j == 0 || tIMGroupMemberRoleFilter == null) {
                QLog.m5693e(TAG, "invalid param, groupId: " + str + "|flags: " + j + "|filter: " + tIMGroupMemberRoleFilter);
                tIMValueCallBack.onError(BaseConstants.ERR_INVALID_PARAMETERS, "invalid params");
                return;
            }
            GroupNativeManager.nativeGetGroupMembersByFilter(str, j, tIMGroupMemberRoleFilter.value(), list, j2, new ICallback<TIMGroupMemberSucc>(tIMValueCallBack) { // from class: com.tencent.imsdk.group.GroupBaseManager.19
                public void done(TIMGroupMemberSucc tIMGroupMemberSucc) {
                    QLog.m5692i(GroupBaseManager.TAG, "nativeGetGroupMembersByFilter success");
                    super.done((C412219) tIMGroupMemberSucc);
                }

                @Override // com.tencent.imsdk.common.ICallback
                public void fail(int i, String str2) {
                    QLog.m5693e(GroupBaseManager.TAG, "nativeGetGroupMembersByFilter err = " + i + ", desc = " + str2);
                    super.fail(i, str2);
                }
            });
        }
    }

    public static void initGroupModule() {
        GroupNativeManager.nativeInitGroupModule();
        GroupNativeManager.nativeSetGroupListener(new GroupListener() { // from class: com.tencent.imsdk.group.GroupBaseManager.20
            @Override // com.tencent.imsdk.group.GroupListener
            public void onGroupAdd(TIMGroupDetailInfo tIMGroupDetailInfo) {
            }

            @Override // com.tencent.imsdk.group.GroupListener
            public void onGroupDelete(String str) {
            }

            @Override // com.tencent.imsdk.group.GroupListener
            public void onGroupUpdate(String str, TIMGroupTipsElemGroupInfo tIMGroupTipsElemGroupInfo) {
            }

            @Override // com.tencent.imsdk.group.GroupListener
            public void onMemberQuit(String str, List<TIMGroupMemberInfo> list) {
            }

            @Override // com.tencent.imsdk.group.GroupListener
            public void onMemberUpdate(String str, List<TIMGroupMemberInfo> list) {
            }

            @Override // com.tencent.imsdk.group.GroupListener
            public void onMemeberJoin(String str, List<TIMGroupMemberInfo> list) {
            }

            @Override // com.tencent.imsdk.group.GroupListener
            public void onGroupTipsEvent(final TIMGroupTipsElem tIMGroupTipsElem) {
                final TIMGroupEventListener groupEventListener = TIMManager.getInstance().getUserConfig().getGroupEventListener();
                if (groupEventListener != null) {
                    IMContext.getInstance().runOnMainThread(new Runnable() { // from class: com.tencent.imsdk.group.GroupBaseManager.20.1
                        @Override // java.lang.Runnable
                        public void run() {
                            groupEventListener.onGroupTipsEvent(tIMGroupTipsElem);
                        }
                    });
                } else {
                    QLog.m5692i(GroupBaseManager.TAG, "no group event listener found");
                }
            }
        });
    }
}
