package com.seven.movie.user.mvp.model.entity.data;

import com.common.use.util.GsonUtils;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.bean.QaCfTypeList;
import com.seven.movie.commonservice.user.bean.QaTypeInfo;
import com.seven.movie.commonservice.user.bean.QaTypeList;
import com.seven.movie.user.C5753R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ&\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0012\u001a\u00020\nJ\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\fJ\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/data/QATypeHelper;", "", "()V", "KEY_QA_TYPE", "", "resIds", "", "cacheQAType", "", "qaTypeInfo", "Lcom/seven/movie/commonservice/user/bean/QaTypeInfo;", "filterQAType", "", "Lcom/seven/movie/commonservice/user/bean/QaCfTypeList;", "qaTypeList", "type", "", "getListBeanType", "getQAType", "getQaCfTypeList", "getQaTypeList", "Lcom/seven/movie/commonres/entity/MyListBean;", "isShowQuestion", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class QATypeHelper {
    public static final QATypeHelper INSTANCE = new QATypeHelper();
    @NotNull
    public static final String KEY_QA_TYPE = "key_qa_type";
    private static final int[] resIds;

    public final int getListBeanType(int i) {
        switch (i) {
            case 2:
                return 302;
            case 3:
                return 303;
            case 4:
                return 300;
            case 5:
                return 304;
            case 6:
            default:
                return -1;
            case 7:
                return 301;
            case 8:
                return 305;
            case 9:
                return 306;
            case 10:
                return 307;
        }
    }

    static {
        int i = C5753R.mipmap.fb_type_film;
        int i2 = C5753R.mipmap.fb_type_other;
        resIds = new int[]{C5753R.mipmap.fb_type_upload, C5753R.mipmap.fb_type_agent, C5753R.mipmap.fb_type_rchg, C5753R.mipmap.fb_type_wd, i, i, C5753R.mipmap.fb_type_live, C5753R.mipmap.fb_type_game, i2, i2};
    }

    private QATypeHelper() {
    }

    public final void cacheQAType(@NotNull QaTypeInfo qaTypeInfo) {
        Intrinsics.checkNotNullParameter(qaTypeInfo, "qaTypeInfo");
        SessionManager.getDefault().putCommonCache(KEY_QA_TYPE, GsonUtils.toJson(qaTypeInfo));
    }

    @NotNull
    public final QaTypeInfo getQAType() {
        QaTypeInfo qaTypeInfo = (QaTypeInfo) GsonUtils.fromJson(SessionManager.getDefault().getCommonCache(KEY_QA_TYPE), (Class<Object>) QaTypeInfo.class);
        return qaTypeInfo != null ? qaTypeInfo : new QaTypeInfo();
    }

    @Nullable
    public final List<MyListBean> getQaTypeList() {
        List<QaTypeList> qaTypeList = getQAType().getQaTypeList();
        ArrayList arrayList = new ArrayList();
        if (qaTypeList != null) {
            for (QaTypeList qaTypeList2 : qaTypeList) {
                boolean z = true;
                if (!(qaTypeList2.getId() == 1 || qaTypeList2.getId() == 6 || qaTypeList2.getId() >= 11)) {
                    MyListBean myListBean = new MyListBean();
                    myListBean.setName(qaTypeList2.getName());
                    if (qaTypeList2.getState() != 1) {
                        z = false;
                    }
                    myListBean.setShowItem(z);
                    myListBean.setType(INSTANCE.getListBeanType(qaTypeList2.getId()));
                    myListBean.setResId(resIds[qaTypeList2.getId() - 2]);
                    arrayList.add(myListBean);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final List<QaCfTypeList> getQaCfTypeList(int i) {
        List<QaCfTypeList> list;
        List<QaCfTypeList> qaCfTypeList = getQAType().getQaCfTypeList();
        if (qaCfTypeList != null) {
            list = new ArrayList<>();
            for (Object obj : qaCfTypeList) {
                boolean z = true;
                if (((QaCfTypeList) obj).getCfStatus() != 1) {
                    z = false;
                }
                if (z) {
                    list.add(obj);
                }
            }
        } else {
            list = null;
        }
        return filterQAType(list, i);
    }

    public final boolean isShowQuestion() {
        List<QaTypeList> qaTypeList = getQAType().getQaTypeList();
        if (qaTypeList == null) {
            qaTypeList = new ArrayList<>();
        }
        int size = qaTypeList.size();
        for (int i = 0; i < size; i++) {
            if (qaTypeList.get(i).getId() == 1) {
                return qaTypeList.get(i).getState() == 1;
            }
        }
        return false;
    }

    @Nullable
    public final List<QaCfTypeList> filterQAType(@Nullable List<QaCfTypeList> list, int i) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (i == ((QaCfTypeList) obj).getQaId()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
