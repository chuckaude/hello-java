import java.util.HashMap;
import java.util.Map;

public class IdorDemo {

	static class Document {
		final int id;
		final String owner;
		final String contents;

		Document(int id, String owner, String contents) {
			this.id = id;
			this.owner = owner;
			this.contents = contents;
		}
	}

	private static final Map<Integer, Document> documents = new HashMap<>();

	static {
		documents.put(1001, new Document(
				1001, "alice", "Alice's confidential document"));

		documents.put(1002, new Document(
				1002, "bob", "Bob's confidential document"));
	}

	// INTENTIONALLY VULNERABLE:
	// Uses the attacker-controlled document ID without checking ownership.
	static String getDocument(String currentUser, int documentId) {
		Document document = documents.get(documentId);

		if (document == null) {
			return "Not found";
		}

		return document.contents;
	}

	public static void main(String[] args) {
		if (args.length != 1) {
			System.err.println("Usage: java IdorDemo <document-id>");
			System.exit(1);
		}

		String currentUser = "alice";

		// Untrusted/user-controlled input
		int documentId = Integer.parseInt(args[0]);

		System.out.println(getDocument(currentUser, documentId));
	}
}
