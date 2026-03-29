pub(crate) struct User {
    id: String,
    email: String,
    password: String,
    is_admin: bool,
    person_id: String,
}

impl User {
    pub(crate) fn new(
        id: String,
        email: String,
        password: String,
        is_admin: bool,
        person_id: String,
    ) -> Self {
        Self {
            id,
            email,
            password,
            is_admin,
            person_id,
        }
    }
}
