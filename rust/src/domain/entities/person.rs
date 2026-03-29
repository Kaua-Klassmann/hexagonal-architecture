pub(crate) struct Person {
    id: String,
    name: String,
}

impl Person {
    pub(crate) fn new(id: String, name: String) -> Self {
        Self { id, name }
    }
}
