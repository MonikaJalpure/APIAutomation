package com.api.utils;

import java.io.IOException;
import java.util.Properties;

import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Store;

public class EmailUtil {
	
	public static String readEmail() throws MessagingException, IOException, InterruptedException {
	Properties props = new Properties();
	props.put("mail.store.protocol", "imaps");

	Session session = Session.getInstance(props);
	Store store = session.getStore();
	store.connect("imap.gmail.com", "monikasjalpure@gmail.com", "ewem yfqu xvwr vdmb");

	Folder inbox = store.getFolder("INBOX");
	inbox.open(Folder.READ_ONLY);
	
	for (int i = 0; i < 5; i += 5) {
        Message[] messages = inbox.getMessages();

        for (int j = messages.length - 1; j >= 0; j--) {
            String body = messages[j].getContent().toString();
            if (body.contains("reset") || body.contains("token=")) {
                return body;
            }
        }

        Thread.sleep(5000); // wait 5 seconds
    }

    throw new RuntimeException("Reset email not received");
	}
}
