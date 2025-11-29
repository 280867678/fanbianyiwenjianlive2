package com.niming.weipa.p297db;

import com.niming.weipa.model.MessageModel;
import java.util.List;

/* renamed from: com.niming.weipa.db.MessageUtil */
/* loaded from: classes2.dex */
public class MessageUtil {
    public static void remove(String str) {
        AppDataBase.getInstance().messageDao().delete(str);
    }

    public static void save(List<MessageModel> list) {
        for (MessageModel messageModel : list) {
            save(messageModel);
        }
    }

    public static void removeALL() {
        AppDataBase.getInstance().historySearchDao().deleteAll();
    }

    private static void save(MessageModel messageModel) {
        AppDataBase.getInstance().messageDao().save(messageModel);
    }

    public static List<MessageModel> getUnReadMessage() {
        return AppDataBase.getInstance().messageDao().getAll();
    }
}
