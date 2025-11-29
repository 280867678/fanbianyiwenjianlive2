package com.limit.shortvideo.p348dc;

import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.shortvideo.dc.PersonFollowEvent */
/* loaded from: classes.dex */
public final class PersonFollowEvent {
    private final int status;
    private final String userId;

    public PersonFollowEvent(String str, int i) {
        C7234l.m30617e(str, "userId");
        this.userId = str;
        this.status = i;
    }

    public static /* synthetic */ PersonFollowEvent copy$default(PersonFollowEvent personFollowEvent, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = personFollowEvent.userId;
        }
        if ((i2 & 2) != 0) {
            i = personFollowEvent.status;
        }
        return personFollowEvent.copy(str, i);
    }

    public final String component1() {
        return this.userId;
    }

    public final int component2() {
        return this.status;
    }

    public final PersonFollowEvent copy(String str, int i) {
        C7234l.m30617e(str, "userId");
        return new PersonFollowEvent(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PersonFollowEvent)) {
            return false;
        }
        PersonFollowEvent personFollowEvent = (PersonFollowEvent) obj;
        return C7234l.m30613a(this.userId, personFollowEvent.userId) && this.status == personFollowEvent.status;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUserId() {
        return this.userId;
    }

    public int hashCode() {
        return (this.userId.hashCode() * 31) + this.status;
    }

    public String toString() {
        return "PersonFollowEvent(userId=" + this.userId + ", status=" + this.status + ')';
    }
}
