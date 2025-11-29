package org.fourthline.cling.support.renderingcontrol.lastchange;

import java.util.Map.Entry;
import org.fourthline.cling.model.types.BooleanDatatype;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;
import org.fourthline.cling.support.lastchange.EventedValue;
import org.fourthline.cling.support.model.Channel;
import org.fourthline.cling.support.shared.AbstractMap.SimpleEntry;

public class EventedValueChannelMute extends EventedValue<ChannelMute> {
    protected Datatype getDatatype() {
        return null;
    }

    public EventedValueChannelMute(ChannelMute channelMute) {
        super((Object) channelMute);
    }

    public EventedValueChannelMute(Entry<String, String>[] entryArr) {
        super((Entry[]) entryArr);
    }

    protected ChannelMute valueOf(Entry<String, String>[] entryArr) throws InvalidValueException {
        Channel channel = null;
        Boolean bool = channel;
        for (Entry entry : entryArr) {
            if (((String) entry.getKey()).equals("channel")) {
                channel = Channel.valueOf((String) entry.getValue());
            }
            if (((String) entry.getKey()).equals("val")) {
                bool = new BooleanDatatype().valueOf((String) entry.getValue());
            }
        }
        if (channel == null || bool == null) {
            return null;
        }
        return new ChannelMute(channel, bool);
    }

    public Entry<String, String>[] getAttributes() {
        r0 = new Entry[2];
        r0[0] = new SimpleEntry("val", new BooleanDatatype().getString(((ChannelMute) getValue()).getMute()));
        r0[1] = new SimpleEntry("channel", ((ChannelMute) getValue()).getChannel().name());
        return r0;
    }

    public String toString() {
        return ((ChannelMute) getValue()).toString();
    }
}
