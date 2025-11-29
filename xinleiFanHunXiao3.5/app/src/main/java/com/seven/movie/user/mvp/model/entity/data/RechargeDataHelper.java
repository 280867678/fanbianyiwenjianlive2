package com.seven.movie.user.mvp.model.entity.data;

import com.seven.movie.user.mvp.model.entity.rep.QuestionTypeData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/data/RechargeDataHelper;", "", "()V", "RECG_MANUAL", "", "RECG_OHTER", "RECG_SELF_HELP", "RECG_WALLET", "names", "", "", "types", "getRechargeDatas", "Lcom/seven/movie/user/mvp/model/entity/rep/QuestionTypeData;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class RechargeDataHelper {
    public static final RechargeDataHelper INSTANCE = new RechargeDataHelper();
    public static final int RECG_MANUAL = 40002;
    public static final int RECG_OHTER = 40001;
    public static final int RECG_SELF_HELP = 40001;
    public static final int RECG_WALLET = 40003;
    private static List<String> names;
    private static List<Integer> types;

    static {
        List<Integer> mutableListOf;
        List<String> mutableListOf2;
        mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(40001, 40002, 40003, 40001);
        types = mutableListOf;
        mutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf("自助充值", "人工充值", "钱包支付", "其他");
        names = mutableListOf2;
    }

    private RechargeDataHelper() {
    }

    @NotNull
    public final List<QuestionTypeData> getRechargeDatas() {
        ArrayList arrayList = new ArrayList();
        int size = types.size();
        for (int i = 0; i < size; i++) {
            QuestionTypeData questionTypeData = new QuestionTypeData();
            questionTypeData.setText(names.get(i));
            questionTypeData.setType(types.get(i).intValue());
            arrayList.add(questionTypeData);
        }
        return arrayList;
    }
}
