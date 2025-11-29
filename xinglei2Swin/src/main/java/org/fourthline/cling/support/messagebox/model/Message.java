package org.fourthline.cling.support.messagebox.model;

import java.util.Random;
import org.fourthline.cling.support.messagebox.parser.MessageDOM;
import org.fourthline.cling.support.messagebox.parser.MessageDOMParser;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.seamless.xml.DOMElement;
import org.seamless.xml.DOMParser;

public abstract class Message implements ElementAppender {
    private final Category category;
    private DisplayType displayType;
    private final int id;
    protected final Random randomGenerator;

    public enum Category {
        SMS(r2),
        INCOMING_CALL("Incoming Call"),
        SCHEDULE_REMINDER("Schedule Reminder");
        
        public String text;

        private Category(String str) {
            this.text = str;
        }
    }

    public enum DisplayType {
        MINIMUM("Minimum"),
        MAXIMUM("Maximum");
        
        public String text;

        private DisplayType(String str) {
            this.text = str;
        }
    }

    public Message(Category category, DisplayType displayType) {
        this(0, category, displayType);
    }

    public Message(int i, Category category, DisplayType displayType) {
        this.randomGenerator = new Random();
        if (i == 0) {
            i = this.randomGenerator.nextInt(Integer.MAX_VALUE);
        }
        this.id = i;
        this.category = category;
        this.displayType = displayType;
    }

    public int getId() {
        return this.id;
    }

    public Category getCategory() {
        return this.category;
    }

    public DisplayType getDisplayType() {
        return this.displayType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                return this.id == ((Message) obj).id;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.id;
    }

    public String toString() {
        String str = "";
        try {
            DOMParser messageDOMParser = new MessageDOMParser();
            MessageDOM messageDOM = (MessageDOM) messageDOMParser.createDocument();
            DOMElement createRoot = messageDOM.createRoot(messageDOMParser.createXPath(), "Message");
            ((MessageElement) createRoot.createChild("Category")).setContent(getCategory().text);
            ((MessageElement) createRoot.createChild("DisplayType")).setContent(getDisplayType().text);
            appendMessageElements(createRoot);
            return messageDOMParser.print(messageDOM, 0, false).replaceAll("<Message xmlns=\"urn:samsung-com:messagebox-1-0\">", str).replaceAll("</Message>", str);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}
