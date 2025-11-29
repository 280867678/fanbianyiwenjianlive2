package com.niming.weipa.db;

import com.niming.weipa.model.MessageModel;
import java.util.List;

/* loaded from: classes2.dex */
public class MessageUtil {
    public static List<MessageModel> getUnReadMessage() {
        return AppDataBase.getInstance().messageDao().getAll();
    }

    public static void remove(String str) {
        AppDataBase.getInstance().messageDao().delete(str);
    }

    public static void removeALL() {
        AppDataBase.getInstance().historySearchDao().deleteAll();
    }

    public static void save(List<MessageModel> list) {
        for (MessageModel messageModel : list) {
            save(messageModel);
        }
    }

    private static void save(MessageModel messageModel) {
        AppDataBase.getInstance().messageDao().save(messageModel);
    }
}
