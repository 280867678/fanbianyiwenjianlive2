package p477jc.imui.commons.models;

import java.util.Date;
import java.util.List;

/* renamed from: jc.imui.commons.models.IConversation */
/* loaded from: classes.dex */
public interface IConversation {
    String getConvPhoto();

    String getConvTitle();

    Date getCreatedAt();

    String getId();

    IMessage getLastMsg();

    int getUnreadCount();

    List<IUser> getUsers();

    void setLastMsg(IMessage iMessage);
}
