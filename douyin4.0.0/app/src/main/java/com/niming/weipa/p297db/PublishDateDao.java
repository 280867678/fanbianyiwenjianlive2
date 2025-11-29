package com.niming.weipa.p297db;

import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.model.PublishFloorModel;
import com.niming.weipa.model.PublishFloorModelList;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.CommonExt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PublishDateDao.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00020\u0006`\u000eJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J \u0010\u0010\u001a\u00020\u00042\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00060\rj\b\u0012\u0004\u0012\u00020\u0006`\u000eH\u0002J\u000e\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/db/PublishDateDao;", "", "()V", "delete", "", FileDownloadBroadcastHandler.f27633b, "Lcom/niming/weipa/model/PublishFloorModel;", "deleteByCreateTime", "createTime", "", "getPublishFloorModelList", "Lcom/niming/weipa/model/PublishFloorModelList;", "getPublishFloorModelListList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "save", "saveData", "publishFloorModelList", "updateData", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.db.PublishDateDao */
/* loaded from: classes2.dex */
public final class PublishDateDao {
    public static final PublishDateDao INSTANCE = new PublishDateDao();

    private PublishDateDao() {
    }

    public final void save(@NotNull PublishFloorModel model) {
        Intrinsics.checkParameterIsNotNull(model, "model");
        ArrayList<PublishFloorModel> publishFloorModelListList = getPublishFloorModelListList();
        publishFloorModelListList.add(model);
        saveData(publishFloorModelListList);
    }

    public final void updateData(@NotNull PublishFloorModel model) {
        Intrinsics.checkParameterIsNotNull(model, "model");
        ArrayList<PublishFloorModel> publishFloorModelListList = getPublishFloorModelListList();
        PublishFloorModel publishFloorModel = null;
        for (PublishFloorModel publishFloorModel2 : publishFloorModelListList) {
            if (publishFloorModel2.getCreateTime() == model.getCreateTime()) {
                publishFloorModel = publishFloorModel2;
            }
        }
        if (publishFloorModel == null) {
            publishFloorModelListList.add(model);
        } else {
            model.update(publishFloorModel, model);
        }
        saveData(publishFloorModelListList);
    }

    public final void delete(@NotNull PublishFloorModel model) {
        Intrinsics.checkParameterIsNotNull(model, "model");
        ArrayList<PublishFloorModel> publishFloorModelListList = getPublishFloorModelListList();
        if (publishFloorModelListList.size() != 0) {
            ArrayList a = CommonExt.m6539a(new PublishFloorModel[0]);
            for (PublishFloorModel publishFloorModel : publishFloorModelListList) {
                if (publishFloorModel.getCreateTime() == model.getCreateTime()) {
                    a.add(publishFloorModel);
                }
            }
            publishFloorModelListList.removeAll(a);
            saveData(publishFloorModelListList);
        }
    }

    public final void deleteByCreateTime(long j) {
        ArrayList<PublishFloorModel> publishFloorModelListList = getPublishFloorModelListList();
        if (publishFloorModelListList.size() != 0) {
            ArrayList a = CommonExt.m6539a(new PublishFloorModel[0]);
            for (PublishFloorModel publishFloorModel : publishFloorModelListList) {
                if (publishFloorModel.getCreateTime() == j) {
                    a.add(publishFloorModel);
                }
            }
            publishFloorModelListList.removeAll(a);
            saveData(publishFloorModelListList);
        }
    }

    private final PublishFloorModelList getPublishFloorModelList() {
        PublishFloorModelList publishFloorModelList = (PublishFloorModelList) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29082G, (Class<Object>) PublishFloorModelList.class);
        return publishFloorModelList != null ? publishFloorModelList : new PublishFloorModelList();
    }

    @NotNull
    public final ArrayList<PublishFloorModel> getPublishFloorModelListList() {
        ArrayList<PublishFloorModel> publishFloorModels = getPublishFloorModelList().getPublishFloorModels();
        return publishFloorModels != null ? publishFloorModels : CommonExt.m6539a(new PublishFloorModel[0]);
    }

    private final void saveData(ArrayList<PublishFloorModel> arrayList) {
        PublishFloorModelList publishFloorModelList = getPublishFloorModelList();
        publishFloorModelList.setPublishFloorModels(arrayList);
        ConfigUtil.m12047a().m12044a(AbstractC5211a.f29082G, publishFloorModelList);
    }
}
